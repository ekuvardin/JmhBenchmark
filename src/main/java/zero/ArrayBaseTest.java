package zero;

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
Benchmark                 (size)  Mode  Cnt     Score    Error  Units
ArrayBaseTest.simpleInt    10000  avgt    5    41.147 ±  0.763  us/op
ArrayBaseTest.simpleInt  1000000  avgt    5  4275.304 ± 37.951  us/op

 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
@Warmup(iterations = 5)
@Measurement(iterations = 6)
@State(Scope.Benchmark)
public class ArrayBaseTest {

    @Param({"10000","1000000"})
    int size;

    static final int BASE = 1;

    int[] simpleArray;

    @CompilerControl(CompilerControl.Mode.DONT_INLINE)
    static int work(int x) {
        return x;
    }

    @Setup
    public void setup() {
        simpleArray = new int[size];
    }

    @Benchmark
    public void simpleInt(Blackhole bh) {
        for (var i = 0; i < size; i++)
        {
            simpleArray[i] = work(i);
        }

        for (var i = 0; i < size; i++)
        {
            simpleArray[i] = work(simpleArray[i] + 1);
        }
    }

    public static void main(String[] args) {
        Options opt = new OptionsBuilder()
                .include(ArrayBaseTest.class.getSimpleName())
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
