public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Задание 1: Потоки и join ===");
        Task1_Printer.runTask();

        System.out.println("\n=== Задание 2: Гонка и синхронизация ===");
        Task2_Counter.runTask();

        System.out.println("\n=== Задание 3: ExecutorService и Future ===");
        Task3_SegmentSum.runTask();
    }
}
