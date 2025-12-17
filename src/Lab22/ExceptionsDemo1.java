package Lab22;
import Lab17.Project;
import Lab17.ProjectStatus;
import Lab18.ProjectContainer;
import Lab19.FileManager;
import java.io.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionsDemo1 {

    public static void main(String[] args) {
        System.out.println("=== ЛАБОРАТОРНАЯ 22: ОБРАБОТКА ИСКЛЮЧЕНИЙ (TRY-CATCH) ===\n");

        Scanner scanner = new Scanner(System.in);

        // 1. Демонстрация try-catch при работе с числами
        System.out.println("1. Обработка исключений при вводе чисел:");
        handleNumberInput(scanner);

        // 2. Демонстрация try-catch при работе с массивами
        System.out.println("\n2. Обработка исключений при работе с массивами:");
        handleArrayOperations();

        // 3. Демонстрация try-catch при работе с файлами
        System.out.println("\n3. Обработка исключений при работе с файлами:");
        handleFileOperations();

        // 4. Демонстрация try-catch при работе с проектами
        System.out.println("\n4. Обработка исключений в бизнес-логике проектов:");
        handleProjectOperations(scanner);

        // 5. Множественные блоки catch
        System.out.println("\n5. Множественные блоки catch:");
        handleMultipleExceptions(scanner);

        // 6. Блок finally
        System.out.println("\n6. Использование блока finally:");
        demonstrateFinallyBlock();

        scanner.close();
        System.out.println("\n=== ДЕМОНСТРАЦИЯ ЗАВЕРШЕНА ===");
    }

    // 1. Обработка исключений при вводе чисел
    private static void handleNumberInput(Scanner scanner) {
        while (true) {
            try {
                System.out.print("Введите бюджет проекта (число): ");
                double budget = scanner.nextDouble();

                if (budget <= 0) {
                    throw new IllegalArgumentException("Бюджет должен быть положительным числом!");
                }

                System.out.printf("Бюджет проекта: %.2f (корректное значение)%n", budget);
                scanner.nextLine(); // Очистка буфера
                break;

            } catch (InputMismatchException e) {
                System.err.println("Ошибка: Введено нечисловое значение!");
                scanner.nextLine(); // Очистка некорректного ввода
                System.out.println("Пожалуйста, введите число (например: 50000)");

            } catch (IllegalArgumentException e) {
                System.err.println("Ошибка проверки: " + e.getMessage());
                System.out.println("Пожалуйста, введите положительное число");
            }
        }
    }

    // 2. Обработка исключений при работе с массивами
    private static void handleArrayOperations() {
        ProjectContainer<Project> container = createTestProjects();

        try {
            // Попытка получить проект с неверным индексом
            System.out.println("Попытка получить проект с индексом 10...");
            Project project = container.getProject(10); // IndexOutOfBoundsException
            System.out.println("Проект: " + project.getName());

        } catch (IndexOutOfBoundsException e) {
            System.err.println("Ошибка индекса: " + e.getMessage());
            System.out.println("Доступные индексы: 0 - " + (container.getSize() - 1));

            // Показать доступные проекты
            System.out.println("Доступные проекты:");
            for (int i = 0; i < container.getSize(); i++) {
                System.out.println(i + ": " + container.getProject(i).getName());
            }
        }
    }

    // 3. Обработка исключений при работе с файлами
    private static void handleFileOperations() {
        String[] testFiles = {
                "project_data/projects.txt",  // Существующий файл
                "project_data/not_exist.txt", // Несуществующий файл
                "project_data",               // Директория вместо файла
                "invalid/path/file.txt"       // Некорректный путь
        };

        for (String filePath : testFiles) {
            System.out.println("\nПопытка чтения файла: " + filePath);

            try {
                File file = new File(filePath);

                // Проверка существования
                if (!file.exists()) {
                    throw new FileNotFoundException("Файл не существует: " + filePath);
                }

                // Проверка, что это файл, а не директория
                if (!file.isFile()) {
                    throw new IOException("Указанный путь не является файлом: " + filePath);
                }

                // Проверка доступности для чтения
                if (!file.canRead()) {
                    throw new IOException("Нет прав на чтение файла: " + filePath);
                }

                // Чтение файла
                try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                    String firstLine = reader.readLine();
                    System.out.println("Первая строка файла: " + (firstLine != null ? firstLine : "(пусто)"));
                }

            } catch (FileNotFoundException e) {
                System.err.println("Файл не найден: " + e.getMessage());

            } catch (IOException e) {
                System.err.println("Ошибка ввода-вывода: " + e.getMessage());

            } catch (SecurityException e) {
                System.err.println("Ошибка безопасности: " + e.getMessage());
            }
        }
    }

    // 4. Обработка исключений в бизнес-логике проектов
    private static void handleProjectOperations(Scanner scanner) {
        ProjectContainer<Project> container = createTestProjects();

        try {
            System.out.print("Введите ID проекта для изменения статуса: ");
            int projectId = scanner.nextInt();
            scanner.nextLine(); // Очистка буфера

            Project project = container.getProjectById(projectId);

            if (project == null) {
                throw new IllegalArgumentException("Проект с ID=" + projectId + " не найден!");
            }

            System.out.println("Найден проект: " + project.getName());
            System.out.println("Текущий статус: " + project.getStatus().getDisplayName());

            System.out.print("Введите новый статус (PLANNED, ACTIVE, ON_HOLD, FINISHED, CANCELLED): ");
            String statusStr = scanner.nextLine().toUpperCase();

            try {
                ProjectStatus newStatus = ProjectStatus.valueOf(statusStr);

                if (project.changeStatus(newStatus)) {
                    System.out.println("Статус успешно изменен!");
                } else {
                    System.out.println("Невозможно изменить статус: недопустимый переход");
                }

            } catch (IllegalArgumentException e) {
                System.err.println("Ошибка: некорректное значение статуса: " + statusStr);
                System.out.println("Допустимые значения: PLANNED, ACTIVE, ON_HOLD, FINISHED, CANCELLED");
            }

        } catch (InputMismatchException e) {
            System.err.println("Ошибка: необходимо ввести число для ID проекта!");
            scanner.nextLine(); // Очистка буфера

        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка бизнес-логики: " + e.getMessage());
        }
    }

    // 5. Множественные блоки catch
    private static void handleMultipleExceptions(Scanner scanner) {
        System.out.println("Введите данные для создания проекта:");

        try {
            System.out.print("Название проекта: ");
            String name = scanner.nextLine();

            System.out.print("Бюджет проекта: ");
            double budget = Double.parseDouble(scanner.nextLine());

            System.out.print("Срок выполнения (в днях): ");
            int days = Integer.parseInt(scanner.nextLine());

            // Проверки бизнес-логики
            if (name.trim().isEmpty()) {
                throw new IllegalArgumentException("Название проекта не может быть пустым!");
            }

            if (budget <= 0) {
                throw new IllegalArgumentException("Бюджет должен быть положительным!");
            }

            if (days <= 0) {
                throw new IllegalArgumentException("Срок выполнения должен быть положительным!");
            }

            if (budget > 1000000) {
                throw new IllegalArgumentException("Бюджет превышает максимально допустимый!");
            }

            System.out.printf("Проект '%s' создан успешно! Бюджет: %.2f, Срок: %d дней%n",
                    name, budget, days);

        } catch (NumberFormatException e) {
            System.err.println("Ошибка формата числа: " + e.getMessage());
            System.out.println("Пожалуйста, вводите числа в правильном формате (например: 50000 или 90)");

        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка проверки данных: " + e.getMessage());

        } catch (Exception e) {
            System.err.println("Неизвестная ошибка: " + e.getMessage());
        }
    }

    // 6. Демонстрация блока finally
    private static void demonstrateFinallyBlock() {
        BufferedReader reader = null;

        try {
            System.out.println("Открытие файла для чтения...");
            reader = new BufferedReader(new FileReader("project_data/projects.txt"));

            String line = reader.readLine();
            System.out.println("Первая строка файла: " + line);

            // Имитация ошибки
            if (Math.random() > 0.5) {
                throw new IOException("Имитация случайной ошибки при чтении!");
            }

        } catch (IOException e) {
            System.err.println("Ошибка при работе с файлом: " + e.getMessage());

        } finally {
            System.out.println("Выполнение блока finally...");

            if (reader != null) {
                try {
                    reader.close();
                    System.out.println("Поток чтения закрыт в блоке finally");
                } catch (IOException e) {
                    System.err.println("Ошибка при закрытии потока: " + e.getMessage());
                }
            }
        }

        // Демонстрация try-with-resources (Java 7+)
        System.out.println("\nДемонстрация try-with-resources:");
        try (BufferedReader autoReader = new BufferedReader(
                new FileReader("project_data/projects.txt"))) {

            String line = autoReader.readLine();
            System.out.println("Прочитано с try-with-resources: " + line);

        } catch (IOException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
        // Поток автоматически закрывается
    }

    // Вспомогательный метод для создания тестовых проектов
    private static ProjectContainer<Project> createTestProjects() {
        ProjectContainer<Project> container = new ProjectContainer<>("Тестовые проекты");

        container.addProject(new Project("Проект A", "2024-01-01", "2024-06-30", 50000));
        container.addProject(new Project("Проект B", "2024-02-01", "2024-08-31", 75000));
        container.addProject(new Project("Проект C", "2024-03-01", "2024-09-30", 100000));

        return container;
    }
}
