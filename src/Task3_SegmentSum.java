import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Task3_SegmentSum implements Callable<Long> {
    private final int start;
    private final int end;

    public Task3_SegmentSum(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public Long call() {
        long sum = 0;
        for (int i = start; i <= end; i++) {
            sum += i;
        }
        return sum;
    }

    public static void runTask() throws InterruptedException, ExecutionException {
        int N = 50_000;
        int S = 4;

        // Однопоточный эталон
        long expectedSum = 0;
        for (int i = 1; i <= N; i++) expectedSum += i;

        ExecutorService executor = Executors.newFixedThreadPool(4);
        List<Future<Long>> futures = new ArrayList<>();

        int segmentSize = N / S;
        for (int i = 0; i < S; i++) {
            int start = i * segmentSize + 1;
            int end = (i == S - 1) ? N : (i + 1) * segmentSize;
            futures.add(executor.submit(new Task3_SegmentSum(start, end)));
        }

        long totalSum = 0;
        for (Future<Long> future : futures) {
            totalSum += future.get(); // Получаем результат
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Эталон (однопоточный): " + expectedSum);
        System.out.println("Многопоточный результат: " + totalSum);
        System.out.println("Совпадает: " + (expectedSum == totalSum));
    }
}
