package Lab20;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ReadFromFileDemo {

    // Метод для чтения файла построчно
    public static List<String> readFileLineByLine(String filePath) {
        List<String> lines = new ArrayList<>();
        FileReader fileReader = null;
        BufferedReader bufferedReader = null;

        try {
            File file = new File(filePath);

            // Проверка существования файла
            if (!file.exists()) {
                System.out.println("Файл не найден: " + filePath);
                return lines;
            }

            if (!file.isFile()) {
                System.out.println("Указанный путь не является файлом: " + filePath);
                return lines;
            }

            System.out.println("Чтение файла: " + filePath);
            System.out.println("Размер файла: " + file.length() + " байт");

            fileReader = new FileReader(file);
            bufferedReader = new BufferedReader(fileReader);

            String line;
            int lineNumber = 1;

            // Чтение файла построчно
            while ((line = bufferedReader.readLine()) != null) {
                lines.add(line);
                System.out.printf("Строка %d: %s%n", lineNumber, line);
                lineNumber++;
            }

            System.out.println("\nЧтение файла выполнено успешно!");
            System.out.println("Прочитано строк: " + (lineNumber - 1));

        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        } finally {
            // Корректное закрытие потоков
            try {
                if (bufferedReader != null) bufferedReader.close();
                if (fileReader != null) fileReader.close();
            } catch (IOException e) {
                System.err.println("Ошибка при закрытии потоков: " + e.getMessage());
            }
        }

        return lines;
    }

    // Метод для анализа файла проектов
    public static void analyzeProjectsFile(String filePath) {
        System.out.println("\n=== АНАЛИЗ ФАЙЛА ПРОЕКТОВ ===");

        List<String> lines = readFileLineByLine(filePath);

        if (lines.isEmpty()) {
            System.out.println("Файл пуст или не удалось прочитать");
            return;
        }

        // Простой анализ содержимого
        System.out.println("\n=== СТАТИСТИКА ПРОЧИТАННОГО ФАЙЛА ===");
        System.out.println("Всего строк: " + lines.size());

        // Подсчет упоминаний ключевых слов
        int projectCount = 0;
        int budgetMentions = 0;
        int activeMentions = 0;

        for (String line : lines) {
            if (line.contains("Проект #")) {
                projectCount++;
            }
            if (line.toLowerCase().contains("бюджет")) {
                budgetMentions++;
            }
            if (line.toLowerCase().contains("активный")) {
                activeMentions++;
            }
        }

        System.out.println("Найдено упоминаний проектов: " + projectCount);
        System.out.println("Упоминаний бюджета: " + budgetMentions);
        System.out.println("Упоминаний активности: " + activeMentions);

        // Вывод первых 5 строк
        System.out.println("\n=== ПЕРВЫЕ 5 СТРОК ФАЙЛА ===");
        for (int i = 0; i < Math.min(5, lines.size()); i++) {
            System.out.println(lines.get(i));
        }
    }

    // Метод для чтения CSV файла
    public static void readCSVFile(String filePath) {
        System.out.println("\n=== ЧТЕНИЕ CSV ФАЙЛА ===");

        List<String> lines = readFileLineByLine(filePath);

        if (lines.size() > 1) {
            System.out.println("\n=== СОДЕРЖИМОЕ CSV ===");
            // Пропускаем заголовок
            for (int i = 1; i < lines.size(); i++) {
                String[] columns = lines.get(i).split(";");
                if (columns.length >= 5) {
                    System.out.printf("Проект: %s, Бюджет: %s, Статус: %s%n",
                            columns[1], columns[3], columns[2]);
                }
            }
        }
    }

    // Метод для демонстрации работы с разными файлами
    public static void demonstrateFileOperations() {
        System.out.println("=== ЛАБОРАТОРНАЯ 20: ЧТЕНИЕ ФАЙЛА ===\n");

        String baseDir = "project_data";

        // Проверка существования директории
        File directory = new File(baseDir);
        if (!directory.exists() || !directory.isDirectory()) {
            System.out.println("Директория '" + baseDir + "' не найдена!");
            System.out.println("Сначала выполните лабораторную работу 19 (запись в файл)");
            return;
        }

        // 1. Чтение основного файла проектов
        String projectsFile = baseDir + File.separator + "projects.txt";
        analyzeProjectsFile(projectsFile);

        // 2. Чтение файла экспорта
        String exportFile = baseDir + File.separator + "projects_export.txt";
        System.out.println("\n");
        readFileLineByLine(exportFile);

        // 3. Чтение CSV файла
        String csvFile = baseDir + File.separator + "projects.csv";
        readCSVFile(csvFile);

        // 4. Попытка чтения несуществующего файла
        System.out.println("\n=== ПОПЫТКА ЧТЕНИЯ НЕСУЩЕСТВУЮЩЕГО ФАЙЛА ===");
        String nonExistentFile = baseDir + File.separator + "not_found.txt";
        readFileLineByLine(nonExistentFile);

        // 5. Демонстрация обработки больших файлов (постраничное чтение)
        System.out.println("\n=== ПОСТРАНИЧНОЕ ЧТЕНИЕ ===");
        readFileByPages(projectsFile, 10); // Чтение по 10 строк за раз
    }

    // Метод для постраничного чтения файла
    private static void readFileByPages(String filePath, int pageSize) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNumber = 0;
            int pageNumber = 1;

            System.out.println("Чтение файла постранично (по " + pageSize + " строк):");

            while ((line = reader.readLine()) != null) {
                if (lineNumber % pageSize == 0) {
                    System.out.println("\n--- Страница " + pageNumber + " ---");
                    pageNumber++;
                }

                System.out.printf("%4d: %s%n", lineNumber + 1, line);
                lineNumber++;

                // Имитация паузы для демонстрации
                if (lineNumber % pageSize == 0 && lineNumber < 30) {
                    try {
                        Thread.sleep(500); // Пауза 0.5 секунды
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }

            System.out.println("\nВсего прочитано строк: " + lineNumber);

        } catch (IOException e) {
            System.err.println("Ошибка при постраничном чтении: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        demonstrateFileOperations();
        System.out.println("\n=== ЧТЕНИЕ ФАЙЛОВ ЗАВЕРШЕНО ===");
    }
}
