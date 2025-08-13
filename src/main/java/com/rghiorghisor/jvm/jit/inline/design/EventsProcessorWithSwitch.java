package com.rghiorghisor.jvm.jit.inline.design;

public class EventsProcessorWithSwitch {

    private final UserEventProcessor userEventProcessor = new UserEventProcessor();

    private final SystemEventProcessor systemEventProcessor = new SystemEventProcessor();

    private final AdminEventProcessor adminEventProcessor = new AdminEventProcessor();

    public int process(Event event) {
        switch (event.getType()) {
            case USER_EVENT:
                return userEventProcessor.process((UserEvent) event);
            case SYSTEM_EVENT:
                return systemEventProcessor.process((SystemEvent) event);
            case ADMIN_EVENT:
                return adminEventProcessor.process((AdminEvent) event);
            default:
                throw new IllegalArgumentException("Unknown event type: " + event.getType());
        }
    }
}
