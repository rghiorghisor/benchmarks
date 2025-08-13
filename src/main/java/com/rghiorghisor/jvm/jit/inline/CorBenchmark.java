package com.rghiorghisor.jvm.jit.inline;

import com.rghiorghisor.jvm.jit.inline.design.AdminEvent;
import com.rghiorghisor.jvm.jit.inline.design.Event;
import com.rghiorghisor.jvm.jit.inline.design.EventsProcessor;
import com.rghiorghisor.jvm.jit.inline.design.EventsProcessorWithSwitch;
import com.rghiorghisor.jvm.jit.inline.design.SystemEvent;
import com.rghiorghisor.jvm.jit.inline.design.UserEvent;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;
import org.openjdk.jmh.infra.Blackhole;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Benchmark for comparing performance of Map vs switch.
 */
@BenchmarkMode(Mode.Throughput)
@Fork(jvmArgsAppend = {"-XX:+UnlockDiagnosticVMOptions", "-XX:+LogCompilation", "-XX:LogFile=hotspot-cor-%p.log", "-XX:+PrintCompilation", "-XX:+PrintInlining", "-XX:+PrintAssembly"})
@OutputTimeUnit(TimeUnit.SECONDS)
@State(Scope.Thread)
@Warmup(iterations = 1, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 1, time = 9, timeUnit = TimeUnit.SECONDS)
public class CorBenchmark {

    private EventsProcessor processor;

    private EventsProcessorWithSwitch processorWithSwitch;

    private List<Event> events;

    @Setup
    public void setup() {
        processor = new EventsProcessor();
        processorWithSwitch = new EventsProcessorWithSwitch();
        events = new ArrayList<>(10000);

        for (int i = 0; i < 10000; i++) {
            int eventType = i % 3;

            switch (eventType) {
                case 0:
                    events.add(new UserEvent(i));
                    break;
                case 1:
                    events.add(new SystemEvent(i));
                    break;
                case 2:
                    events.add(new AdminEvent(i));
                    break;
            }
        }
    }

    @Benchmark
    public void processEventsWithMap(Blackhole bh) {
        long sum = 0;
        for (Event event : events) {
            sum += processor.process(event);
        }
        bh.consume(sum);
    }

    @Benchmark
    public void processEventsWithSwitch(Blackhole bh) {
        long sum = 0;
        for (Event event : events) {
            sum += processorWithSwitch.process(event);
        }
        bh.consume(sum);
    }
}
