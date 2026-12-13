package ai.sentisense;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;

class VersionAndNetworkTest {
    @Test
    void versionMatchesThePom() throws Exception {
        String pom = new String(Files.readAllBytes(Path.of("pom.xml")), StandardCharsets.UTF_8);
        Matcher m = Pattern.compile("<artifactId>sentisense-java</artifactId>\\s*<version>([^<]+)</version>").matcher(pom);
        assertTrue(m.find(), "project version not found in pom.xml");
        assertEquals(m.group(1), Version.VERSION);
    }

    @Test
    void theNetworkGuardIsInstalled() {
        assertTrue(NoNetworkGuard.installed());
    }

    @Test
    void aClientOnTheRealTransportFailsOnTheGuardAndIsRecorded() {
        int before = NoNetworkGuard.ATTEMPTS.size();
        SentiSense client = SentiSense.builder().apiKey("k").maxRetries(0).build();
        assertThrows(RuntimeException.class, () -> client.stocks().getQuote("AAPL"));
        assertTrue(NoNetworkGuard.ATTEMPTS.size() > before, "the guard did not see the attempt");
        assertEquals("app.sentisense.ai", NoNetworkGuard.ATTEMPTS.get(NoNetworkGuard.ATTEMPTS.size() - 1).getHost());
    }
}
