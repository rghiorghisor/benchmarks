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
public class SimpleInlineWithMathBenchmark {

    @Benchmark
    public int baseline() {
        int sum = 0;
        for (int i = 0; i < 1000; i++) {
            sum += (i % 100) * 2 + 1;
        }
        return sum;
    }

    @Benchmark
    public int fullCalculation() {
        int sum = 0;
        for (int i = 0; i < 1000; i++) {
            sum += fastCalculation(i % 100);
        }

        return sum;
    }

    private int fastCalculation(int x) {
        return x * 2 + 1;
    }

    @CompilerControl(CompilerControl.Mode.DONT_INLINE)
    private int fastCalculationNoInline(int x) {
        return x * 2 + 1;
    }

    @Benchmark
    public int fullCalculationNoInline() {
        int sum = 0;
        for (int i = 0; i < 1000; i++) {
            sum += fastCalculationNoInline(i % 100);
        }

        return sum;
    }
}
