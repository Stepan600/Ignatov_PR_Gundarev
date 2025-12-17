package Lab17;

import Lab17.Project;
import Lab17.ProjectStatus;
import Lab17.Task;

public class EnumDemo {
    public static void main(String[] args) {
        System.out.println("=== ДЕМОНСТРАЦИЯ ENUM (Вариант 7 - Проект) ===\n");

        // 1. Создание объектов проекта
        Project project1 = new Project("Разработка мобильного приложения",
                "2024-03-01", "2024-08-31", 75000, ProjectStatus.ACTIVE);

        Project project2 = new Project("Внедрение ERP системы",
                "2024-01-15", "2024-12-15", 150000);

        System.out.println("1. Созданные проекты:");
        System.out.println(project1.getDetails());
        System.out.println();
        System.out.println(project2.getDetails());

        // 2. Демонстрация методов enum
        System.out.println("\n2. Методы enum ProjectStatus:");
        System.out.println("Все значения enum:");
        for (ProjectStatus status : ProjectStatus.values()) {
            System.out.printf("  %s (ID: %d) - %s%n",
                    status.getDisplayName(), status.getId(), status.getDescription());
        }

        // 3. Проверка переходов между статусами
        System.out.println("\n3. Проверка допустимых переходов статусов:");
        System.out.println("PLANNED -> ACTIVE: " +
                ProjectStatus.PLANNED.canTransitionTo(ProjectStatus.ACTIVE));
        System.out.println("ACTIVE -> PLANNED: " +
                ProjectStatus.ACTIVE.canTransitionTo(ProjectStatus.PLANNED));
        System.out.println("FINISHED -> ACTIVE: " +
                ProjectStatus.FINISHED.canTransitionTo(ProjectStatus.ACTIVE));

        // 4. Изменение статусов проектов
        System.out.println("\n4. Изменение статусов проектов:");

        // Допустимый переход
        boolean success1 = project2.changeStatus(ProjectStatus.ACTIVE);
        System.out.println("Результат изменения статуса проекта 2: " + (success1 ? "Успешно" : "Неудачно"));

        // Недопустимый переход (попытка изменить завершенный проект)
        System.out.println("\nПопытка недопустимого перехода:");
        Project project3 = new Project("Тестовый проект", "2024-01-01", "2024-01-31",
                10000, ProjectStatus.FINISHED);
        boolean success2 = project3.changeStatus(ProjectStatus.ACTIVE);
        System.out.println("Результат изменения статуса проекта 3: " + (success2 ? "Успешно" : "Неудачно"));

        // 5. Получение статуса по ID
        System.out.println("\n5. Получение статуса по ID:");
        ProjectStatus statusById = ProjectStatus.getById(2);
        System.out.println("Статус с ID=2: " + statusById.getDisplayName());

        // 6. Проверка, является ли проект активным
        System.out.println("\n6. Проверка активности проектов:");
        System.out.println("Проект 1 активный: " + project1.getStatus().isActive());
        System.out.println("Проект 2 активный: " + project2.getStatus().isActive());

        // 7. Работа с задачами
        System.out.println("\n7. Работа с задачами проекта:");
        Task task1 = new Task("Дизайн интерфейса", "Иван Петров");
        Task task2 = new Task("Написание кода", "Анна Сидорова");

        project1.addTask(task1);
        project1.addTask(task2);

        task1.complete();

        System.out.println("\nЗадачи проекта '" + project1.getName() + "':");
        for (Task task : project1.getTasks()) {
            System.out.println("  " + task);
        }

        // 8. Дополнительные проверки
        System.out.println("\n8. Дополнительные проверки:");
        System.out.println("Оставшийся бюджет проекта 1 при затратах 25000: " +
                project1.calculateRemainingBudget(25000));
        System.out.println("Проект 1 просрочен (на 2024-09-01): " +
                project1.isOverdue("2024-09-01"));

        System.out.println("\n=== ДЕМОНСТРАЦИЯ ЗАВЕРШЕНА ===");
    }
}
