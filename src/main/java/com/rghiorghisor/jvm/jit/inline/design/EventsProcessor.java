package com.rghiorghisor.jvm.jit.inline.design;

import java.util.HashMap;
import java.util.Map;

public class EventsProcessor {

    private final Map<EventType, EventProcessor> processors = new HashMap<>();

    public EventsProcessor() {
        processors.put(EventType.USER_EVENT, new UserEventProcessor());
        processors.put(EventType.SYSTEM_EVENT, new SystemEventProcessor());
        processors.put(EventType.ADMIN_EVENT, new AdminEventProcessor());
    }

    public int process(Event event) {
        return processors.get(event.getType()).process(event);
    }

}
