package ai.sentisense;

import ai.sentisense.http.Transport;
import ai.sentisense.http.TransportRequest;
import ai.sentisense.http.TransportResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** A transport that answers from a queue and records every request. */
final class FakeTransport implements Transport {
    interface Step {
        TransportResponse answer(TransportRequest request) throws IOException, InterruptedException;
    }

    final List<TransportRequest> requests = new ArrayList<>();
    private final Deque<Step> steps = new ArrayDeque<>();
    private Step fallback;

    FakeTransport respond(int status, String body, String... headerPairs) {
        steps.add(request -> response(status, body, headerPairs));
        return this;
    }

    FakeTransport fail(IOException error) {
        steps.add(request -> {
            throw error;
        });
        return this;
    }

    /** Answers every request not covered by the queue. */
    FakeTransport always(int status, String body, String... headerPairs) {
        fallback = request -> response(status, body, headerPairs);
        return this;
    }

    static TransportResponse response(int status, String body, String... headerPairs) {
        Map<String, List<String>> headers = new LinkedHashMap<>();
        for (int i = 0; i + 1 < headerPairs.length; i += 2) {
            headers.put(headerPairs[i], List.of(headerPairs[i + 1]));
        }
        return new TransportResponse(
                status, headers, body == null ? null : body.getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public TransportResponse send(TransportRequest request) throws IOException, InterruptedException {
        requests.add(request);
        Step step = steps.poll();
        if (step == null) {
            step = fallback;
        }
        if (step == null) {
            throw new AssertionError("Unexpected request: " + request.getMethod() + " " + request.getUri());
        }
        return step.answer(request);
    }

    TransportRequest last() {
        return requests.get(requests.size() - 1);
    }
}
