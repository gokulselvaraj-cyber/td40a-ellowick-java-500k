package com.vantersea.contracts;

import java.util.ArrayList;
import java.util.List;

/** In-memory event bus used by services and tests. */
public final class EventBus {
    private final List<String> published = new ArrayList<>();

    public void publish(String topic, String payload) {
        published.add(topic + "=" + payload);
    }

    public List<String> published() {
        return List.copyOf(published);
    }
}
