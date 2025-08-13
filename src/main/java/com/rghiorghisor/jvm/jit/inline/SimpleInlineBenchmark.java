package com.rghiorghisor.jvm.jit.inline;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.CompilerControl;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.Throughput)
@Fork(jvmArgsAppend = {"-XX:+UnlockDiagnosticVMOptions", "-XX:+LogCompilation", "-XX:LogFile=hotspot-cor-%p.log", "-XX:+PrintCompilation", "-XX:+PrintInlining", "-XX:+PrintAssembly"})
@OutputTimeUnit(TimeUnit.SECONDS)
@State(Scope.Thread)
@Warmup(iterations = 1, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 1, time = 9, timeUnit = TimeUnit.SECONDS)
public class SimpleInlineBenchmark {

    private final int value = 5;

    @Benchmark
    public int baseline() {
        return value;
    }

    @Benchmark
    public int withInlining() {
        return process(value);
    }

    public int process(int input) {
        return input * 2;
    }

    @Benchmark
    public int withoutInlining() {
        return processNoInline(value);
    }

    @CompilerControl(CompilerControl.Mode.DONT_INLINE)
    public int processNoInline(int input) {
        return input * 2;
    }
}