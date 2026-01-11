import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Task4 {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Задание 4. Путь к папке: ");
        String dir = sc.nextLine();
        System.out.print("Слово для поиска: ");
        String word = sc.nextLine();

        Thread searcher = new Thread(() -> {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("merged.txt"))) {
                Files.walk(Paths.get(dir))
                        .filter(p -> p.toString().endsWith(".txt"))
                        .forEach(p -> {
                            try {
                                String content = Files.readString(p);
                                if (content.contains(word)) {
                                    writer.write(content + "\n");
                                }
                            } catch (IOException e) {}
                        });
            } catch (IOException e) { e.printStackTrace(); }
        });

        Thread censor = new Thread(() -> {
            try {
                searcher.join(); // Ждем завершения поиска
                List<String> forbidden = Files.readAllLines(Paths.get("forbidden.txt"));
                String content = Files.readString(Paths.get("merged.txt"));

                for (String fWord : forbidden) {
                    content = content.replace(fWord, "[***]");
                }

                Files.writeString(Paths.get("cleaned.txt"), content);
                System.out.println("Цензура завершена. Файл cleaned.txt готов.");
            } catch (Exception e) { e.printStackTrace(); }
        });

        searcher.start(); censor.start();
        searcher.join(); censor.join();
    }
}
