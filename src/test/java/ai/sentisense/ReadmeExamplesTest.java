package ai.sentisense;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.ToolProvider;
import org.junit.jupiter.api.Test;

/**
 * Every Java snippet in the README compiles against this build, so a renamed method or option
 * fails here instead of in a reader's editor. A block whose lines are all calls on
 * {@code client} compiles line by line as expressions; any other block compiles as a method body,
 * with {@code client} in scope unless the block declares it.
 */
class ReadmeExamplesTest {
    private static final Pattern JAVA_BLOCK = Pattern.compile("```java\\n(.*?)```", Pattern.DOTALL);

    static List<String> javaBlocks() throws Exception {
        String readme = new String(Files.readAllBytes(Path.of("README.md")), StandardCharsets.UTF_8);
        List<String> blocks = new ArrayList<>();
        Matcher m = JAVA_BLOCK.matcher(readme);
        while (m.find()) {
            blocks.add(m.group(1));
        }
        return blocks;
    }

    static String source(List<String> blocks) {
        Set<String> imports = new LinkedHashSet<>(List.of(
                "import ai.sentisense.*;",
                "import ai.sentisense.models.*;",
                "import ai.sentisense.params.*;",
                "import java.time.Duration;",
                "import java.util.List;"));
        StringBuilder methods = new StringBuilder();
        int n = 0;
        for (String block : blocks) {
            List<String> body = new ArrayList<>();
            for (String line : block.split("\n")) {
                if (line.startsWith("import ")) {
                    imports.add(line.trim());
                } else {
                    body.add(line);
                }
            }
            List<String> code = body.stream().filter(l -> !l.trim().isEmpty()).collect(Collectors.toList());
            boolean callList = !code.isEmpty() && code.stream().allMatch(l -> l.startsWith("client."));
            boolean declaresClient = body.stream().anyMatch(l -> l.contains("SentiSense client ="));
            methods.append("    static void block").append(n++).append("(")
                    .append(declaresClient ? "" : "SentiSense client")
                    .append(") throws Exception {\n");
            int expr = 0;
            for (String line : body) {
                if (callList && !line.trim().isEmpty()) {
                    methods.append("        Object e").append(expr++).append(" = ")
                            .append(line.replaceAll("\\s*//.*$", "")).append(";\n");
                } else {
                    methods.append("        ").append(line).append("\n");
                }
            }
            methods.append("    }\n");
        }
        return String.join("\n", imports) + "\n\nclass ReadmeSnippets {\n" + methods + "}\n";
    }

    @Test
    void everyJavaSnippetInTheReadmeCompiles() throws Exception {
        List<String> blocks = javaBlocks();
        assertTrue(blocks.size() >= 20, "found " + blocks.size() + " java blocks; the extractor went blind");
        String source = source(blocks);

        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        assertNotNull(compiler, "the tests need a JDK to compile the README snippets");
        String classpath = String.join(File.pathSeparator,
                location(SentiSense.class), location(ObjectMapper.class),
                location(JsonParser.class), location(JsonProperty.class));
        Path out = Files.createTempDirectory("readme-snippets");
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        JavaFileObject file = new SimpleJavaFileObject(
                URI.create("string:///ReadmeSnippets.java"), JavaFileObject.Kind.SOURCE) {
            @Override
            public CharSequence getCharContent(boolean ignoreEncodingErrors) {
                return source;
            }
        };
        boolean ok = compiler.getTask(null, null, diagnostics,
                List.of("-classpath", classpath, "-d", out.toString(), "-proc:none", "-Xlint:none",
                        "--release", "11"),
                null, List.of(file)).call();
        List<String> errors = diagnostics.getDiagnostics().stream()
                .filter(d -> d.getKind() == Diagnostic.Kind.ERROR)
                .map(d -> "line " + d.getLineNumber() + ": " + d.getMessage(null) + "\n    "
                        + source.split("\n")[(int) d.getLineNumber() - 1].trim())
                .collect(Collectors.toList());
        assertEquals(List.of(), errors, "README snippets that do not compile");
        assertTrue(ok);
    }

    private static String location(Class<?> type) throws Exception {
        return Path.of(type.getProtectionDomain().getCodeSource().getLocation().toURI()).toString();
    }
}
