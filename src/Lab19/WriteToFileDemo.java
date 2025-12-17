package Lab19;

import Lab17.Project;
import Lab17.ProjectStatus;
import Lab18.ProjectContainer;
import Lab17.Task;
import Lab19.FileManager;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class WriteToFileDemo {
    public static void main(String[] args) {
        System.out.println("=== ЛАБОРАТОРНАЯ 19: ЗАПИСЬ В ФАЙЛ ===\n");

        // 1. Создание директории для данных
        String baseDir = "project_data";
        boolean dirCreated = FileManager.createDirectory(baseDir);

        if (!dirCreated) {
            System.out.println("Не удалось создать директорию. Программа завершена.");
            return;
        }

        // 2. Создание и наполнение контейнера проектов
        ProjectContainer<Project> projectContainer = new ProjectContainer<>("Основные проекты 2024");

        // Создание проектов
        Project project1 = new Project("Разработка CRM системы",
                "2024-01-15", "2024-06-30", 50000, ProjectStatus.ACTIVE);

        Project project2 = new Project("Модернизация сайта",
                "2024-03-01", "2024-05-31", 30000, ProjectStatus.ACTIVE);

        Project project3 = new Project("Внедрение ИИ",
                "2024-06-01", "2024-12-31", 150000, ProjectStatus.PLANNED);

        Project project4 = new Project("Обновление инфраструктуры",
                "2023-11-01", "2024-02-28", 80000, ProjectStatus.FINISHED);

        // Добавление задач в проекты
        project1.addTask(new Task("Анализ требований", "Иван Петров"));
        project1.addTask(new Task("Проектирование архитектуры", "Анна Сидорова"));
        project2.addTask(new Task("Дизайн интерфейса", "Сергей Иванов"));
        project2.addTask(new Task("Тестирование", "Мария Кузнецова"));

        // Добавление проектов в контейнер
        projectContainer.addProject(project1);
        projectContainer.addProject(project2);
        projectContainer.addProject(project3);
        projectContainer.addProject(project4);

        System.out.println("\nСоздано проектов: " + projectContainer.getSize());

        // 3. Запись проектов в файл
        String projectsFilePath = baseDir + File.separator + "projects.txt";
        System.out.println("\nЗапись проектов в файл: " + projectsFilePath);
        FileManager.writeProjectsToFile(projectContainer, projectsFilePath);

        // 4. Запись строкового представления объектов в отдельный файл
        String objectsFilePath = baseDir + File.separator + "projects_export.txt";
        System.out.println("\nЭкспорт объектов в файл: " + objectsFilePath);
        FileManager.writeObjectsToFile(projectContainer.getProjects(), objectsFilePath);

        // 5. Дополнительная демонстрация: запись в CSV формат
        String csvFilePath = baseDir + File.separator + "projects.csv";
        System.out.println("\nЗапись в CSV формат: " + csvFilePath);
        writeProjectsToCSV(projectContainer, csvFilePath);

        // 6. Проверка созданных файлов
        System.out.println("\n=== ПРОВЕРКА СОЗДАННЫХ ФАЙЛОВ ===");
        File dataDir = new File(baseDir);
        if (dataDir.exists() && dataDir.isDirectory()) {
            System.out.println("Содержимое директории '" + baseDir + "':");
            File[] files = dataDir.listFiles();
            if (files != null) {
                for (File file : files) {
                    System.out.printf("  %s (размер: %d байт)%n",
                            file.getName(), file.length());
                }
            }
        }

        System.out.println("\n=== ЗАПИСЬ В ФАЙЛ ЗАВЕРШЕНА ===");
        System.out.println("Файлы созданы в директории: " + dataDir.getAbsolutePath());
    }

    // Метод для записи проектов в CSV формат
    private static void writeProjectsToCSV(ProjectContainer<Project> container, String filePath) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            // Заголовок CSV
            writer.println("ID;Название;Статус;Бюджет;Дата начала;Дата окончания;Активный");

            // Данные
            for (Project project : container.getProjects()) {
                writer.printf("%d;%s;%s;%.2f;%s;%s;%s%n",
                        project.getId(),
                        project.getName(),
                        project.getStatus().getDisplayName(),
                        project.getBudget(),
                        project.getStartDate(),
                        project.getEndDate(),
                        project.getStatus().isActive() ? "Да" : "Нет"
                );
            }

            System.out.println("CSV файл создан: " + filePath);
        } catch (IOException e) {
            System.err.println("Ошибка при записи CSV: " + e.getMessage());
        }
    }
}
