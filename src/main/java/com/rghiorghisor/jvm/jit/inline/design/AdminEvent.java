package com.rghiorghisor.jvm.jit.inline.design;

public class AdminEvent extends Event {

    public AdminEvent(int value) {
        super(EventType.ADMIN_EVENT, value);
    }
}