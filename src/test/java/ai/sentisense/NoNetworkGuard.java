package ai.sentisense;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

/**
 * No test may reach the network. Registered for every test class through extension
 * autodetection, this replaces the JVM's default proxy selector, which the JDK HTTP client
 * consults before it opens any connection, with one that records the attempt and refuses it.
 */
public final class NoNetworkGuard implements BeforeAllCallback {
    static final List<URI> ATTEMPTS = new CopyOnWriteArrayList<>();

    private static final ProxySelector GUARD = new ProxySelector() {
        @Override
        public List<Proxy> select(URI uri) {
            ATTEMPTS.add(uri);
            throw new IllegalStateException("Network access in tests is not allowed: " + uri);
        }

        @Override
        public void connectFailed(URI uri, SocketAddress address, IOException e) {}
    };

    static {
        ProxySelector.setDefault(GUARD);
    }

    @Override
    public void beforeAll(ExtensionContext context) {
        if (ProxySelector.getDefault() != GUARD) {
            ProxySelector.setDefault(GUARD);
        }
    }

    static boolean installed() {
        return ProxySelector.getDefault() == GUARD;
    }
}
