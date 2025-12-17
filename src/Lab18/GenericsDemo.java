package Lab18;

import Lab17.Project;
import Lab17.ProjectStatus;

public class GenericsDemo {
    public static void main(String[] args) {
        System.out.println("=== ДЕМОНСТРАЦИЯ GENERICS (Вариант 7 - Проект) ===\n");

        // 1. Создание проектов
        Project project1 = new Project("Веб-сайт компании",
                "2024-02-01", "2024-04-30", 25000, ProjectStatus.ACTIVE);

        Project project2 = new Project("Мобильное приложение",
                "2024-03-15", "2024-09-15", 80000, ProjectStatus.PLANNED);

        Project project3 = new Project("Система аналитики",
                "2024-01-10", "2024-06-30", 120000, ProjectStatus.ACTIVE);

        Project project4 = new Project("Интеграция с CRM",
                "2024-04-01", "2024-12-31", 60000, ProjectStatus.FINISHED);

        // 2. Создание обобщенного контейнера
        System.out.println("1. Создание обобщенного контейнера:");
        ProjectContainer<Project> activeProjects = new ProjectContainer<>("Активные проекты", project1);

        // 3. Добавление проектов в контейнер
        System.out.println("\n2. Добавление проектов в контейнер:");
        activeProjects.addProject(project2);
        activeProjects.addProject(project3);
        activeProjects.addProject(project4);

        // 4. Вывод всех проектов
        System.out.println("\n3. Вывод всех проектов:");
        activeProjects.displayAllProjects();

        // 5. Получение проекта по индексу
        System.out.println("\n4. Получение проекта по индексу:");
        Project retrievedProject = activeProjects.getProject(1);
        System.out.println("Проект с индексом 1: " + retrievedProject.getName());

        // 6. Получение проекта по ID
        System.out.println("\n5. Получение проекта по ID:");
        Project projectById = activeProjects.getProjectById(3);
        if (projectById != null) {
            System.out.println("Проект с ID=3: " + projectById.getName());
        }

        // 7. Использование обобщенного метода с ограничением типа
        System.out.println("\n6. Проекты по статусу:");
        var activeProjectsList = activeProjects.getProjectsByStatus(ProjectStatus.ACTIVE);
        System.out.println("Активные проекты:");
        for (Project p : activeProjectsList) {
            System.out.println("  - " + p.getName());
        }

        // 8. Подсчет проектов по статусу
        System.out.println("\n7. Статистика по статусам:");
        System.out.println("Активных проектов: " +
                activeProjects.countProjectsByStatus(ProjectStatus.ACTIVE));
        System.out.println("Запланированных проектов: " +
                activeProjects.countProjectsByStatus(ProjectStatus.PLANNED));
        System.out.println("Завершенных проектов: " +
                activeProjects.countProjectsByStatus(ProjectStatus.FINISHED));

        // 9. Создание нескольких контейнеров с разными типами
        System.out.println("\n8. Несколько контейнеров:");

        // Контейнер только для активных проектов (можно создать подкласс если нужно)
        ProjectContainer<Project> plannedProjects = new ProjectContainer<>("Запланированные проекты");
        plannedProjects.addProject(new Project("Новый проект A", "2024-05-01", "2024-08-31", 35000));
        plannedProjects.addProject(new Project("Новый проект B", "2024-06-01", "2024-10-31", 45000));

        plannedProjects.displayAllProjects();

        // 10. Демонстрация типобезопасности
        System.out.println("\n9. Демонстрация типобезопасности:");

        // Попытка создать контейнер с неправильным типом приведет к ошибке компиляции
        // ProjectContainer<String> invalidContainer = new ProjectContainer<>("Неверный"); // Ошибка компиляции

        // Попытка добавить неправильный тип также приведет к ошибке компиляции
        // activeProjects.addProject("Это строка, а не проект"); // Ошибка компиляции

        System.out.println("Генерация типов обеспечивает безопасность типов на этапе компиляции.");

        // 11. Расчет общего бюджета
        System.out.println("\n10. Финансовый отчет:");
        System.out.println("Общий бюджет активных проектов: " + activeProjects.calculateTotalBudget());
        System.out.println("Общий бюджет запланированных проектов: " + plannedProjects.calculateTotalBudget());

        System.out.println("\n=== ДЕМОНСТРАЦИЯ GENERICS ЗАВЕРШЕНА ===");
    }
}
