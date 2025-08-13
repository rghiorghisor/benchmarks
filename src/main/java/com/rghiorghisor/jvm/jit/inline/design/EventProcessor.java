package com.rghiorghisor.jvm.jit.inline.design;

public interface EventProcessor<T extends Event> {

    int process(T event);

}
