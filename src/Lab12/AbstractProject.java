package Lab12;

import java.util.ArrayList;
import java.util.List;

// Абстрактный базовый класс Project
public abstract class AbstractProject {
    // Поля проекта
    protected String name;
    protected String deadline;
    protected List<String> participants;
    protected double budget;
    protected int progress; // в процентах

    // Конструктор
    public AbstractProject(String name, String deadline, double budget) {
        this.name = name;
        this.deadline = deadline;
        this.budget = budget;
        this.progress = 0;
        this.participants = new ArrayList<>();
    }

    // Абстрактный метод - будет переопределен в наследниках
    public abstract void executeWork();

    // Общий неабстрактный метод
    public void updateProgress(int percent) {
        if (percent >= 0 && percent <= 100) {
            this.progress = percent;
            System.out.println("Прогресс проекта '" + name + "' обновлен: " + progress + "%");
        } else {
            System.out.println("Ошибка: прогресс должен быть от 0 до 100%");
        }
    }

    // Метод для добавления участника
    public void addParticipant(String participant) {
        participants.add(participant);
        System.out.println("Участник '" + participant + "' добавлен в проект '" + name + "'");
    }

    // Метод для отображения информации
    public void displayInfo() {
        System.out.println("=== Информация о проекте ===");
        System.out.println("Название: " + name);
        System.out.println("Дедлайн: " + deadline);
        System.out.println("Бюджет: " + budget);
        System.out.println("Прогресс: " + progress + "%");
        System.out.println("Участники: " + participants.size() + " человек");
    }

    // Геттеры
    public String getName() { return name; }
    public String getDeadline() { return deadline; }
    public double getBudget() { return budget; }
    public int getProgress() { return progress; }
    public List<String> getParticipants() { return participants; }
}