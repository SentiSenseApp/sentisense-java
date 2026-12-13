package ai.sentisense;

import java.util.ArrayList;
import java.util.List;

/** Clients wired to a fake transport and a sleeper that records instead of waiting. */
final class TestClients {
    static final String KEY = "test-key-123";

    private TestClients() {}

    static final class Wired {
        final SentiSense client;
        final FakeTransport transport;
        final List<Long> sleeps;

        Wired(SentiSense client, FakeTransport transport, List<Long> sleeps) {
            this.client = client;
            this.transport = transport;
            this.sleeps = sleeps;
        }
    }

    static Wired wired(int maxRetries) {
        FakeTransport transport = new FakeTransport();
        List<Long> sleeps = new ArrayList<>();
        SentiSense client = SentiSense.builder()
                .apiKey(KEY)
                .transport(transport)
                .maxRetries(maxRetries)
                .env(name -> null)
                .sleeper(sleeps::add)
                .random(() -> 0.5)
                .build();
        return new Wired(client, transport, sleeps);
    }

    static Wired wired() {
        return wired(3);
    }
}
