package com.rghiorghisor.jvm.jit.inline;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;
import java.util.concurrent.TimeUnit;

/**
 * Inline benchmark with different inlining depths.
 */
@BenchmarkMode(Mode.Throughput)
@Fork(jvmArgsAppend = {"-XX:+UnlockDiagnosticVMOptions", "-XX:+LogCompilation", "-XX:LogFile=hotspot-depth-%p.log", "-XX:+PrintCompilation", "-XX:+PrintInlining", "-XX:+PrintAssembly"})
@OutputTimeUnit(TimeUnit.SECONDS)
@State(Scope.Thread)
@Warmup(iterations = 1, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 1, time = 9, timeUnit = TimeUnit.SECONDS)
public class InliningDepthBenchmark {

    @Benchmark
    public int inline8Depth() {
        return a();
    }

    @Benchmark
    public int inline7Depth() {
        return b();
    }

    @Benchmark
    public int inline6Depth() {
        return c();
    }

    @Benchmark
    public int inline5Depth() {
        return d();
    }

    @Benchmark
    public int inline4Depth() {
        return e();
    }

    @Benchmark
    public int inline3Depth() {
        return f();
    }

    @Benchmark
    public int inline2Depth() {
        return g();
    }

    private int a() {
        return b();
    }

    private int b() {
        return c();
    }

    private int c() {
        return d();
    }

    private int d() {
        return e();
    }

    private int e() {
        return f();
    }

    private int f() {
        return g();
    }

    private int g() {
        return h();
    }

    private int h() {
        return 42;
    }
}
