package Lab12;

import java.util.Arrays;

// Класс для IT проектов
public class ITProject extends AbstractProject {
    private String technologyStack;
    private int codeLines;
    private boolean hasTesting;

    public ITProject(String name, String deadline, double budget, String technologyStack) {
        super(name, deadline, budget);
        this.technologyStack = technologyStack;
        this.codeLines = 0;
        this.hasTesting = false;
    }

    // Переопределение абстрактного метода executeWork()
    @Override
    public void executeWork() {
        System.out.println("Выполнение IT проекта: " + name);
        System.out.println("Используемый стек технологий: " + technologyStack);
        System.out.println("Этапы работы:");
        System.out.println("1. Проектирование архитектуры");
        System.out.println("2. Написание кода");
        System.out.println("3. Тестирование");
        System.out.println("4. Деплой");

        if (hasTesting) {
            System.out.println("✓ Тестирование выполнено");
        } else {
            System.out.println("✗ Тестирование не выполнено");
        }

        System.out.println("Написано строк кода: " + codeLines);
    }

    // Переопределение метода displayInfo()
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Тип проекта: IT");
        System.out.println("Технологический стек: " + technologyStack);
        System.out.println("Количество строк кода: " + codeLines);
        System.out.println("Тестирование: " + (hasTesting ? "выполнено" : "не выполнено"));
        System.out.println("==============================");
    }

    // Специфичные методы для IT проекта
    public void writeCode(int lines) {
        codeLines += lines;
        System.out.println("Написано " + lines + " строк кода для проекта '" + name + "'");
        System.out.println("Всего строк кода: " + codeLines);
    }

    public void performTesting() {
        hasTesting = true;
        System.out.println("Тестирование проекта '" + name + "' выполнено");
    }

    public void deploy() {
        System.out.println("Проект '" + name + "' развернут на сервере");
    }

    // Геттеры
    public String getTechnologyStack() { return technologyStack; }
    public int getCodeLines() { return codeLines; }
    public boolean hasTesting() { return hasTesting; }
}