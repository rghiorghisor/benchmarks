package com.rghiorghisor.jvm.jit.inline;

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

import java.util.Random;
import java.util.concurrent.TimeUnit;
@BenchmarkMode(Mode.Throughput)
@Fork(jvmArgsAppend = {"-XX:+UnlockDiagnosticVMOptions", "-XX:+LogCompilation", "-XX:LogFile=hotspot-cor-%p.log", "-XX:+PrintCompilation", "-XX:+PrintInlining", "-XX:+PrintAssembly"})
@OutputTimeUnit(TimeUnit.SECONDS)
@State(Scope.Thread)
@Warmup(iterations = 1, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 1, time = 9, timeUnit = TimeUnit.SECONDS)
public class PolymorphismInliningBenchmark {

    interface Calculator {
        long calculate(long x, long y);
    }

    static class AddCalculator implements Calculator {
        @Override
        public long calculate(long x, long y) {
            return x + y + 1;
        }
    }

    static class MultiplyCalculator implements Calculator {
        @Override
        public long calculate(long x, long y) {
            return x * y + 2;
        }
    }

    static class SubtractCalculator implements Calculator {
        @Override
        public long calculate(long x, long y) {
            return x - y + 3;
        }
    }

    static class DivideCalculator implements Calculator {
        @Override
        public long calculate(long x, long y) {
            return y != 0 ? x / y + 4 : x;
        }
    }

    static class ModCalculator implements Calculator {
        @Override
        public long calculate(long x, long y) {
            return y != 0 ? x % y + 5 : x;
        }
    }

    public static final int ARRAY_SIZE = 1000;

    private Calculator[] monomorphicArray;

    private Calculator[] bimorphicArray;

    private Calculator[] megamorphicArray;

    private long[] dataX;

    private long[] dataY;

    @Setup
    public void setup() {

        Random random = new Random(42);

        // Initialize test data
        dataX = new long[ARRAY_SIZE];
        dataY = new long[ARRAY_SIZE];
        for (int i = 0; i < ARRAY_SIZE; i++) {
            dataX[i] = random.nextInt(100) + 1;
            dataY[i] = random.nextInt(100) + 1;
        }

        // Monomorphic
        monomorphicArray = new Calculator[ARRAY_SIZE];
        AddCalculator addCalc = new AddCalculator();
        for (int i = 0; i < ARRAY_SIZE; i++) {
            monomorphicArray[i] = addCalc; // Same instance, same type
        }

        // Bimorphic
        bimorphicArray = new Calculator[ARRAY_SIZE];
        AddCalculator addCalc2 = new AddCalculator();
        MultiplyCalculator mulCalc = new MultiplyCalculator();
        for (int i = 0; i < ARRAY_SIZE; i++) {
            bimorphicArray[i] = (i % 2 == 0) ? addCalc2 : mulCalc;
        }

        // Megamorphic
        megamorphicArray = new Calculator[ARRAY_SIZE];
        Calculator[] calculators = {
                new AddCalculator(),
                new MultiplyCalculator(),
                new SubtractCalculator(),
                new DivideCalculator(),
                new ModCalculator()
        };

        for (int i = 0; i < ARRAY_SIZE; i++) {
            megamorphicArray[i] = calculators[i % calculators.length];
        }
    }

    @Benchmark
    public long monomorphicCall() {
        long sum = 0;
        for (int i = 0; i < monomorphicArray.length; i++) {
            sum += monomorphicArray[i].calculate(dataX[i], dataY[i]);
        }
        return sum;
    }

    @Benchmark
    public long bimorphicCall() {
        long sum = 0;
        for (int i = 0; i < bimorphicArray.length; i++) {
            sum += bimorphicArray[i].calculate(dataX[i], dataY[i]);
        }
        return sum;
    }

    @Benchmark
    public long megamorphicCall() {
        long sum = 0;
        for (int i = 0; i < megamorphicArray.length; i++) {
            sum += megamorphicArray[i].calculate(dataX[i], dataY[i]);
        }
        return sum;
    }
}