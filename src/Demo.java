import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Выберите задание для демонстрации ---");
            System.out.println("\n--- выполнено с закрытием глаз на много чего тк на каникулах совсеми не нашлось времени для занятий =( ---");
            System.out.println("1. Массив (Сумма и Среднее)");
            System.out.println("2. Файлы (Простые числа и Факториалы)");
            System.out.println("3. Копирование директории осторожно! рекурсия");
            System.out.println("4. Поиск слова и Цензура");
            System.out.println("0. Выход");
            System.out.print("Ваш выбор: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        Task1.main(new String[0]);
                        break;
                    case "2":
                        Task2.main(new String[0]);
                        break;
                    case "3":
                        Task3.main(new String[0]);
                        break;
                    case "4":
                        Task4.main(new String[0]);
                        break;
                    case "0":
                        System.out.println("Выход из программы...");
                        return;
                    default:
                        System.out.println("Неверный выбор. Попробуйте снова.");
                }
            } catch (Exception e) {
                System.err.println("Произошла ошибка при выполнении: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}