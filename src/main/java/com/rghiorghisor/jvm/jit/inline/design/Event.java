package com.rghiorghisor.jvm.jit.inline.design;

public abstract class Event {

    private final EventType type;

    private final int value;

    public Event(EventType type, int value) {
        this.type = type;
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public EventType getType() {
        return type;
    }
}
