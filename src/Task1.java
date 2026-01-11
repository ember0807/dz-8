import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.CountDownLatch;

public class Task1 {
    private static int[] array = new int[10];
    private static int sum = 0;
    private static double average = 0;

    public static void main(String[] args) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);

        Thread filler = new Thread(() -> {
            System.out.println("Поток 1: Заполняю массив...");
            Random r = new Random();
            for (int i = 0; i < array.length; i++) array[i] = r.nextInt(100);
            latch.countDown(); // Сигнал: массив готов
        });

        Thread sumThread = new Thread(() -> {
            try {
                latch.await(); // Ждем Поток 1
                sum = Arrays.stream(array).sum();
                System.out.println("Поток 2: Сумма вычислена.");
            } catch (InterruptedException e) { e.printStackTrace(); }
        });

        Thread avgThread = new Thread(() -> {
            try {
                latch.await(); // Ждем Поток 1
                average = Arrays.stream(array).average().orElse(0);
                System.out.println("Поток 3: Среднее вычислено.");
            } catch (InterruptedException e) { e.printStackTrace(); }
        });

        filler.start(); sumThread.start(); avgThread.start();

        // Ждем завершения вычислений
        sumThread.join(); avgThread.join();

        System.out.println("\n--- РЕЗУЛЬТАТ ЗАДАНИЯ 1 ---");
        System.out.println("Массив: " + Arrays.toString(array));
        System.out.println("Сумма: " + sum);
        System.out.println("Среднее: " + average);
    }
}
