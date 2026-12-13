package ai.sentisense;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import org.junit.jupiter.api.Test;

class PackagingTest {
    /**
     * The MIT notice must travel inside the jar, since a Maven consumer never sees the repository.
     * Dependencies ship their own META-INF/LICENSE, so this looks for ours by content.
     */
    @Test
    void theLicenseShipsWithTheClasses() throws Exception {
        String expected = new String(Files.readAllBytes(Path.of("LICENSE")), StandardCharsets.UTF_8);
        List<String> seen = new ArrayList<>();
        boolean found = false;
        Enumeration<URL> urls = SentiSense.class.getClassLoader().getResources("META-INF/LICENSE");
        while (urls.hasMoreElements()) {
            URL url = urls.nextElement();
            seen.add(url.toString());
            try (InputStream in = url.openStream()) {
                if (new String(in.readAllBytes(), StandardCharsets.UTF_8).equals(expected)) {
                    found = true;
                }
            }
        }
        assertTrue(found, "no META-INF/LICENSE matches the repository LICENSE; saw " + seen);
    }
}
