package boxing;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.CompilerControl;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import org.openjdk.jmh.runner.options.TimeValue;

import java.util.concurrent.TimeUnit;

/*
    Benchmark              (size)  Mode  Cnt     Score    Error  Units
    ArrayTest.simpleInt     10000  avgt    5    44.566 ±  0.071  us/op
    ArrayTest.simpleInt   1000000  avgt    5  4452.717 ±  1.177  us/op
    ArrayTest.simpleInt1    10000  avgt    5    40.453 ±  0.111  us/op
    ArrayTest.simpleInt1  1000000  avgt    5  4153.201 ± 14.940  us/op
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
@Warmup(iterations = 5)
@Measurement(iterations = 6)
@State(Scope.Benchmark)
public class ArrayTest {

    @Param({"10000","1000000"})
    int size;

    int[] simpleArray;

    @CompilerControl(CompilerControl.Mode.DONT_INLINE)
    static int work(int x) {
        return x;
    }

    static int work(int[] simpleArray, int position, int x) {
        simpleArray[position] = x;
        return x;
    }

    @Setup
    public void setup() {
        simpleArray = new int[size];
    }

    @Benchmark
    public void simpleInt1() {
        for (var i = 0; i < size; i++) {
            simpleArray[i] = work(i);
        }

        for (var i = 0; i < size; i++) {
            simpleArray[i] = work(simpleArray[i] + 1);
        }
    }

    @Benchmark
    public void simpleInt(Blackhole bh) {
        for (var i = 0; i < size; i++) {
            bh.consume(work(simpleArray, i, i));
        }

        for (var i = 0; i < size; i++) {
            bh.consume(work(simpleArray, i, i + 1));
        }
    }

    public static void main(String[] args) {
        Options opt = new OptionsBuilder()
                .include(ArrayTest.class.getSimpleName())
                .warmupIterations(5)
                .warmupTime(TimeValue.seconds(1))
                .measurementIterations(5)
                .measurementTime(TimeValue.seconds(1))
                .forks(1)
                .build();
        try {
            new Runner(opt).run();
        } catch (RunnerException e) {
            e.printStackTrace();
        }
    }

}
