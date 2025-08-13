package com.rghiorghisor.jvm.jit.inline.design;

public class UserEventProcessor implements EventProcessor<UserEvent> {

    @Override
    public int process(UserEvent event) {
        return 17 * event.getValue();
    }
}
