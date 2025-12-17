package Lab17;

import java.util.ArrayList;
import java.util.List;

public class Project {
    private static int nextId = 1;

    private int id;
    private String name;
    private String startDate;
    private String endDate;
    private double budget;
    private ProjectStatus status;
    private List<Task> tasks;

    // Конструкторы
    public Project(String name, String startDate, String endDate, double budget, ProjectStatus status) {
        this.id = nextId++;
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.budget = budget;
        this.status = status;
        this.tasks = new ArrayList<>();
    }

    public Project(String name, String startDate, String endDate, double budget) {
        this(name, startDate, endDate, budget, ProjectStatus.PLANNED);
    }

    // Метод для изменения статуса с проверкой
    public boolean changeStatus(ProjectStatus newStatus) {
        if (status.canTransitionTo(newStatus)) {
            System.out.println("Статус проекта '" + name + "' изменен: "
                    + status.getDisplayName() + " -> " + newStatus.getDisplayName());
            status = newStatus;
            return true;
        } else {
            System.out.println("Недопустимый переход статуса: "
                    + status.getDisplayName() + " -> " + newStatus.getDisplayName());
            return false;
        }
    }

    // Метод для добавления задачи
    public void addTask(Task task) {
        tasks.add(task);
        System.out.println("Задача добавлена в проект '" + name + "'");
    }

    // Метод для расчета оставшегося бюджета
    public double calculateRemainingBudget(double spent) {
        return budget - spent;
    }

    // Метод для проверки, является ли проект просроченным
    public boolean isOverdue(String currentDate) {
        // Простая проверка (в реальном приложении нужно парсить даты)
        return status == ProjectStatus.ACTIVE && currentDate.compareTo(endDate) > 0;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public ProjectStatus getStatus() { return status; }
    public List<Task> getTasks() { return tasks; }

    @Override
    public String toString() {
        return String.format("Проект #%d: %s (Статус: %s, Бюджет: %.2f, Срок: %s - %s)",
                id, name, status.getDisplayName(), budget, startDate, endDate);
    }

    // Метод для получения детальной информации
    public String getDetails() {
        return String.format(
                "ID: %d\nНазвание: %s\nСтатус: %s\nБюджет: %.2f\nСроки: %s - %s\nОписание статуса: %s\nАктивный проект: %s",
                id, name, status.getDisplayName(), budget, startDate, endDate,
                status.getDescription(), status.isActive() ? "Да" : "Нет"
        );
    }
}
