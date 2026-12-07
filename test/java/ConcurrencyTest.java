import org.junit.jupiter.api.Test;
import java.util.concurrent.ExecutionException;
import static org.junit.jupiter.api.Assertions.*;

class ConcurrencyTest {

    // Тест 1: Синхронизированный счетчик должен дать эталон
    @Test
    void testSynchronizedCounter() throws InterruptedException {
        Task2_Counter counter = new Task2_Counter();
        int T = 4, I = 10000; // Уменьшим для скорости теста
        Thread[] threads = new Thread[T];
        for (int i = 0; i < T; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < I; j++) counter.incrementSync();
            });
        }
        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join();
        assertEquals(T * I, counter.getSyncCount());
    }

    // Тест 2: Атомарный счетчик должен дать эталон
    @Test
    void testAtomicCounter() throws InterruptedException {
        Task2_Counter counter = new Task2_Counter();
        int T = 4, I = 10000;
        Thread[] threads = new Thread[T];
        for (int i = 0; i < T; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < I; j++) counter.incrementAtomic();
            });
        }
        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join();
        assertEquals(T * I, counter.getAtomicCount());
    }

    // Тест 3: Проверка работы сегментного суммирования (Future)
    @Test
    void testSegmentSum() throws ExecutionException, InterruptedException {
        int N = 50000;
        int S = 4;
        java.util.concurrent.ExecutorService executor = java.util.concurrent.Executors.newFixedThreadPool(4);
        java.util.List<java.util.concurrent.Future<Long>> futures = new java.util.ArrayList<>();
        int segmentSize = N / S;

        for (int i = 0; i < S; i++) {
            int start = i * segmentSize + 1;
            int end = (i == S - 1) ? N : (i + 1) * segmentSize;
            futures.add(executor.submit(new Task3_SegmentSum(start, end)));
        }

        long totalSum = 0;
        for (java.util.concurrent.Future<Long> future : futures) {
            totalSum += future.get();
        }
        executor.shutdown();

        long expectedSum = (long) N * (N + 1) / 2; // Формула суммы арифметической прогрессии
        assertEquals(expectedSum, totalSum);
    }

    // Тест 4: Проверка потоков на завершение (join)
    @Test
    void testPrinterThreadsFinish() throws InterruptedException {
        long startTime = System.currentTimeMillis();
        Task1_Printer.runTask();
        long duration = System.currentTimeMillis() - startTime;
        // Задача должна завершиться, так как join ждет. Проверяем, что не зависла.
        assertTrue(duration < 5000, "Потоки не завершились вовремя");
    }

    // Тест 5: Сумма чисел в маленьком сегменте
    @Test
    void testSmallSegmentSum() throws ExecutionException, InterruptedException {
        Task3_SegmentSum task = new Task3_SegmentSum(1, 10);
        assertEquals(55L, task.call()); // 1+2+...+10 = 55
    }
}