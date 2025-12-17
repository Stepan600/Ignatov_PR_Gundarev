package Lab19;

import Lab17.Project;
import Lab18.ProjectContainer;
import java.io.*;
import java.util.List;

public class FileManager {

    // Метод для создания директории
    public static boolean createDirectory(String dirPath) {
        File directory = new File(dirPath);

        if (!directory.exists()) {
            boolean created = directory.mkdirs();
            if (created) {
                System.out.println("Директория создана: " + dirPath);
                return true;
            } else {
                System.out.println("Не удалось создать директорию: " + dirPath);
                return false;
            }
        } else {
            System.out.println("Директория уже существует: " + dirPath);
            return true;
        }
    }

    // Метод для записи проектов в файл
    public static void writeProjectsToFile(ProjectContainer<Project> container, String filePath) {
        FileWriter fileWriter = null;
        BufferedWriter bufferedWriter = null;
        PrintWriter printWriter = null;

        try {
            fileWriter = new FileWriter(filePath);
            bufferedWriter = new BufferedWriter(fileWriter);
            printWriter = new PrintWriter(bufferedWriter);

            List<Project> projects = container.getProjects();

            // Запись заголовка
            printWriter.println("=== Список проектов ===");
            printWriter.println("Контейнер: " + container.getContainerName());
            printWriter.println("Количество проектов: " + container.getSize());
            printWriter.println("Общий бюджет: " + container.calculateTotalBudget());
            printWriter.println();

            // Запись каждого проекта
            for (int i = 0; i < projects.size(); i++) {
                Project project = projects.get(i);
                printWriter.println("Проект #" + (i + 1) + ":");
                printWriter.println("  Название: " + project.getName());
                printWriter.println("  ID: " + project.getId());
                printWriter.println("  Статус: " + project.getStatus().getDisplayName());
                printWriter.println("  Бюджет: " + project.getBudget());
                printWriter.println("  Сроки: " + project.getStartDate() + " - " + project.getEndDate());
                printWriter.println("  Активный: " + (project.getStatus().isActive() ? "Да" : "Нет"));

                // Задачи проекта
                if (!project.getTasks().isEmpty()) {
                    printWriter.println("  Задачи:");
                    for (var task : project.getTasks()) {
                        printWriter.println("    - " + task.getDescription() +
                                " (Исполнитель: " + task.getAssignee() +
                                ", Завершена: " + (task.isCompleted() ? "Да" : "Нет") + ")");
                    }
                }
                printWriter.println();
            }

            // Запись статистики
            printWriter.println("=== Статистика ===");
            printWriter.println("Активных проектов: " +
                    container.countProjectsByStatus(Lab17.ProjectStatus.ACTIVE));
            printWriter.println("Запланированных: " +
                    container.countProjectsByStatus(Lab17.ProjectStatus.PLANNED));
            printWriter.println("Завершенных: " +
                    container.countProjectsByStatus(Lab17.ProjectStatus.FINISHED));

            System.out.println("Данные успешно записаны в файл: " + filePath);

        } catch (IOException e) {
            System.err.println("Ошибка при записи в файл: " + e.getMessage());
        } finally {
            try {
                if (printWriter != null) printWriter.close();
                if (bufferedWriter != null) bufferedWriter.close();
                if (fileWriter != null) fileWriter.close();
            } catch (IOException e) {
                System.err.println("Ошибка при закрытии потоков: " + e.getMessage());
            }
        }
    }

    // Метод для записи строкового представления объектов
    public static void writeObjectsToFile(List<?> objects, String filePath) {
        try (PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter(filePath)))) {
            writer.println("=== Экспорт объектов ===");
            writer.println("Дата экспорта: " + new java.util.Date());
            writer.println("Количество объектов: " + objects.size());
            writer.println();

            for (Object obj : objects) {
                writer.println(obj.toString());
            }

            System.out.println("Объекты записаны в файл: " + filePath);
        } catch (IOException e) {
            System.err.println("Ошибка при записи объектов: " + e.getMessage());
        }
    }
}
