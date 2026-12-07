import java.util.concurrent.atomic.AtomicInteger;

public class Task2_Counter {
    private int unsafeCount = 0;
    private int syncCount = 0;
    private final AtomicInteger atomicCount = new AtomicInteger(0);

    public void incrementUnsafe() {
        unsafeCount++; // Состояние гонки
    }

    public synchronized void incrementSync() {
        syncCount++; // Синхронизированный метод
    }

    public void incrementAtomic() {
        atomicCount.incrementAndGet(); // Атомарная операция
    }

    public int getUnsafeCount() { return unsafeCount; }
    public int getSyncCount() { return syncCount; }
    public int getAtomicCount() { return atomicCount.get(); }

    public static void runTask() throws InterruptedException {
        int T = 4;
        int I = 100_000;

        Task2_Counter counter = new Task2_Counter();

        // Потоки для unsafe
        Thread[] unsafeThreads = new Thread[T];
        for (int i = 0; i < T; i++) {
            unsafeThreads[i] = new Thread(() -> {
                for (int j = 0; j < I; j++) counter.incrementUnsafe();
            });
        }
        for (Thread t : unsafeThreads) t.start();
        for (Thread t : unsafeThreads) t.join();

        // Потоки для synchronized
        Thread[] syncThreads = new Thread[T];
        for (int i = 0; i < T; i++) {
            syncThreads[i] = new Thread(() -> {
                for (int j = 0; j < I; j++) counter.incrementSync();
            });
        }
        for (Thread t : syncThreads) t.start();
        for (Thread t : syncThreads) t.join();

        // Потоки для Atomic
        Thread[] atomicThreads = new Thread[T];
        for (int i = 0; i < T; i++) {
            atomicThreads[i] = new Thread(() -> {
                for (int j = 0; j < I; j++) counter.incrementAtomic();
            });
        }
        for (Thread t : atomicThreads) t.start();
        for (Thread t : atomicThreads) t.join();

        System.out.println("Эталонное значение: " + (T * I));
        System.out.println("Unsafe result: " + counter.getUnsafeCount());
        System.out.println("Synchronized result: " + counter.getSyncCount());
        System.out.println("Atomic result: " + counter.getAtomicCount());
    }
}
