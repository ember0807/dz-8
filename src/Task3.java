import java.io.IOException;
import java.nio.file.*;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("--- Задание 3: Копирование директории ---");
        System.out.print("Введите путь ОТКУДА (источник): ");
        Path source = Paths.get(sc.nextLine().trim());
        System.out.print("Введите путь КУДА (назначение): ");
        Path target = Paths.get(sc.nextLine().trim());

        // Проверка: существует ли папка-источник
        if (!Files.exists(source)) {
            System.err.println("Ошибка: Исходная папка не найдена!");
            return;
        }

        AtomicInteger count = new AtomicInteger(0);

        Thread copyThread = new Thread(() -> {
            try {
                Files.walk(source).forEach(p -> {
                    try {
                        // Вычисляем путь для нового места
                        Path dest = target.resolve(source.relativize(p));

                        if (Files.isDirectory(p)) {
                            // Создаем папку, если её нет (со всеми родительскими)
                            Files.createDirectories(dest);
                        } else {
                            // Копируем файл
                            Files.copy(p, dest, StandardCopyOption.REPLACE_EXISTING);
                            count.incrementAndGet();
                            System.out.println("Скопирован файл: " + p.getFileName());
                        }
                    } catch (IOException e) {
                        System.err.println("Не удалось скопировать " + p + ": " + e.getMessage());
                    }
                });
            } catch (IOException e) {
                System.err.println("Ошибка при обходе дерева файлов: " + e.getMessage());
            }
        });

        copyThread.start();
        try {
            copyThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\nКопирование завершено!");
        System.out.println("Всего скопировано файлов: " + count.get());
    }
}