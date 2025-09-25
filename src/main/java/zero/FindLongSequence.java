package zero;


import httpServer.zero.LongestConsecutiveKt;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Threads;
import org.openjdk.jmh.annotations.Timeout;
import org.openjdk.jmh.annotations.Warmup;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import org.openjdk.jmh.runner.options.TimeValue;

import java.util.Random;
import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.SECONDS)
@Warmup(iterations = 4)
@Measurement(iterations = 5)
@State(Scope.Benchmark)
public class FindLongSequence {

    private int[] array;

    @Setup(Level.Iteration)
    public void setup() {
        Random random = new Random();
        int arraySize = (int) Math.pow(2.0, 28.0);
        array = new int[arraySize];
        for (int i = 0; i < arraySize; i++) {
            array[i] = random.nextInt();
        }
    }

    @Benchmark
    public int longestConsecutiveFast() {
        return LongestConsecutiveKt.longestConsecutiveFast(array);
    }

    @Benchmark
    public int longestConsecutiveSlow() {
        return LongestConsecutiveKt.longestConsecutiveSlow(array);
    }


    public static void main(String[] args) {
        Options opt = new OptionsBuilder()
                .include(FindLongSequence.class.getSimpleName())
                .warmupIterations(10)
                .warmupTime(TimeValue.seconds(2))
                .measurementIterations(10)
                .measurementTime(TimeValue.seconds(2))
                .forks(1)
                .jvmArgs("-server -Xmx3g")
                .build();
        try {
            new Runner(opt).run();
        } catch (RunnerException e) {
            e.printStackTrace();
        }
    }

}

