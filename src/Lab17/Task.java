package Lab17;

public class Task {
    private String description;
    private String assignee;
    private boolean completed;

    public Task(String description, String assignee) {
        this.description = description;
        this.assignee = assignee;
        this.completed = false;
    }

    public void complete() {
        this.completed = true;
        System.out.println("Задача '" + description + "' завершена");
    }

    // Геттеры и сеттеры
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getAssignee() { return assignee; }
    public void setAssignee(String assignee) { this.assignee = assignee; }
    public boolean isCompleted() { return completed; }

    @Override
    public String toString() {
        return String.format("Задача: %s (Исполнитель: %s, Завершена: %s)",
                description, assignee, completed ? "Да" : "Нет");
    }
}
