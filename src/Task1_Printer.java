public class Task1_Printer implements Runnable {
    private final int threadId;
    private final int linesCount;
    private final String theme;

    public Task1_Printer(int threadId, int linesCount, String theme) {
        this.threadId = threadId;
        this.linesCount = linesCount;
        this.theme = theme;
    }

    @Override
    public void run() {
        for (int i = 1; i <= linesCount; i++) {
            System.out.println(theme + "#printer-" + threadId + "#" + i);
            try {
                Thread.sleep(10); // Небольшая задержка для перемешивания вывода
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void runTask() throws InterruptedException {
        Thread[] threads = new Thread[3];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(new Task1_Printer(i, 10, "hotel"));
        }
        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join(); // Ожидание завершения всех потоков
    }
}
