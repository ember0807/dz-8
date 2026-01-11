import java.io.*;
import java.math.BigInteger;
import java.util.*;
import java.util.concurrent.CountDownLatch;

public class Task2 {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Задание 2. Введите путь к файлу (напр. numbers.txt): ");
        String path = sc.nextLine();
        CountDownLatch latch = new CountDownLatch(1);

        // Поток 1: Генерация
        Thread gen = new Thread(() -> {
            try (PrintWriter out = new PrintWriter(new FileWriter(path))) {
                Random r = new Random();
                for (int i = 0; i < 10; i++) out.println(r.nextInt(15) + 1);
                System.out.println("Файл с числами создан.");
            } catch (IOException e) { e.printStackTrace(); }
            latch.countDown();
        });

        // Поток 2: Простые числа
        Thread primes = new Thread(() -> {
            try {
                latch.await();
                List<Integer> result = new ArrayList<>();
                try (Scanner fileSc = new Scanner(new File(path));
                     PrintWriter out = new PrintWriter(new FileWriter("primes.txt"))) {
                    while (fileSc.hasNextInt()) {
                        int n = fileSc.nextInt();
                        if (isPrime(n)) {
                            result.add(n);
                            out.println(n);
                        }
                    }
                }
                System.out.println("Найдено простых чисел: " + result.size());
            } catch (Exception e) { e.printStackTrace(); }
        });

        // Поток 3: Факториалы
        Thread facts = new Thread(() -> {
            try {
                latch.await();
                int count = 0;
                try (Scanner fileSc = new Scanner(new File(path));
                     PrintWriter out = new PrintWriter(new FileWriter("factorials.txt"))) {
                    while (fileSc.hasNextInt()) {
                        int n = fileSc.nextInt();
                        out.println(n + "! = " + getFactorial(n));
                        count++;
                    }
                }
                System.out.println("Вычислено факториалов: " + count);
            } catch (Exception e) { e.printStackTrace(); }
        });

        gen.start(); primes.start(); facts.start();
        gen.join(); primes.join(); facts.join();
        System.out.println("Задание 2 завершено.");
    }

    private static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) if (n % i == 0) return false;
        return true;
    }

    private static BigInteger getFactorial(int n) {
        BigInteger res = BigInteger.ONE;
        for (int i = 2; i <= n; i++) res = res.multiply(BigInteger.valueOf(i));
        return res;
    }
}
