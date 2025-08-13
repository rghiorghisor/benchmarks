package com.rghiorghisor.jvm.jit.inline.design;

public class AdminEventProcessor implements EventProcessor<AdminEvent> {

    @Override
    public int process(AdminEvent event) {
        return 23 * event.getValue();
    }
}