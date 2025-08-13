package com.rghiorghisor.jvm.jit.inline.design;

public class SystemEventProcessor implements EventProcessor<SystemEvent> {

    @Override
    public int process(SystemEvent event) {
        return 31 * event.getValue();
    }
}
