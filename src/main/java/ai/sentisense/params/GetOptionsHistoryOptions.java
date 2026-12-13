package ai.sentisense.params;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Optional query parameters, set with the chained setters below.
 */
public final class GetOptionsHistoryOptions {
    private String window;

    /** Creates empty options: every parameter is optional. */
    public GetOptionsHistoryOptions() {
    }

    /**
     * Trailing window. Omitted, the API applies its own default of <code>"1y"</code>, and any
     * unrecognised value clamps to <code>"1y"</code> rather than erroring.
     *
     * <p><code>"5y"</code> means "everything stored", which is currently a little over two years, so
     * <code>"5y"</code> and <code>"2y"</code> can answer with nearly the same series. Read the window
     * actually served off <code>OptionsHistory.window</code> rather than assuming you got what you
     * asked for: a FREE key always receives <code>"1y"</code> whatever it requests.
     *
     * @param window the value to send, or {@code null} to leave it out
     * @return these options, for chaining
     */
    public GetOptionsHistoryOptions window(String window) {
        this.window = window;
        return this;
    }

    /**
     * The query parameters these options send, in declaration order. Unset ones are left out.
     *
     * @return a new mutable map
     */
    public Map<String, Object> toQueryParams() {
        Map<String, Object> result = new LinkedHashMap<>();
        QueryMaps.put(result, "window", this.window);
        return result;
    }
}
