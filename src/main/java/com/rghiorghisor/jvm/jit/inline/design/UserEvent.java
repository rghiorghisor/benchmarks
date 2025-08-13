package com.rghiorghisor.jvm.jit.inline.design;

public class UserEvent extends Event {

    public UserEvent(int value) {
        super(EventType.USER_EVENT, value);
    }
}
