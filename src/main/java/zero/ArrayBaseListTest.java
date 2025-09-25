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
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import org.openjdk.jmh.runner.options.TimeValue;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/*
Benchmark                     (size)  Mode  Cnt      Score     Error  Units
ArrayBaseListTest.simpleInt    10000  avgt    5    222.354 ±  15.524  us/op
ArrayBaseListTest.simpleInt  1000000  avgt    5  23946.220 ± 283.531  us/op
 */

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
@Warmup(iterations = 5)
@Measurement(iterations = 6)
@State(Scope.Benchmark)
public class ArrayBaseListTest {

    @Param({"10000", "1000000"})
    int size;

    static final int BASE = 128;

    List<Integer> list;

    @CompilerControl(CompilerControl.Mode.DONT_INLINE)
    static int work(Integer x) {
        return x;
    }

    @Setup
    public void setup() {
        list = new ArrayList<>(size);
        for (var i = 0; i < size; i++) {
            list.add(i);
        }
    }

    @Benchmark
    public void simpleInt() {
        for (var i = 0; i < size; i++) {
            list.set(i, work(i));
        }

        for (var i = 0; i < size; i++) {
            list.set(i, work(list.get(i) + 1));
        }
    }

    public static void main(String[] args) {
        Options opt = new OptionsBuilder()
                .include(ArrayBaseListTest.class.getSimpleName())
                .warmupIterations(8)
                .warmupTime(TimeValue.seconds(2))
                .measurementIterations(5)
                .measurementTime(TimeValue.seconds(2))
                .forks(1)
                .build();
        try {
            new Runner(opt).run();
        } catch (RunnerException e) {
            e.printStackTrace();
        }
    }

}
