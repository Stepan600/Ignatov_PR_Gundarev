package Lab8;

class Project {
    // Инкапсуляция: private поля
    private String name;
    private String deadline;
    private double budget;
    private int progress; // в процентах

    // Конструктор
    public Project(String name, String deadline, double budget) {
        this.name = name;
        this.deadline = deadline;
        setBudget(budget);
        this.progress = 0;
    }

    // Геттеры
    public String getName() {
        return name;
    }

    public String getDeadline() {
        return deadline;
    }

    public double getBudget() {
        return budget;
    }

    public int getProgress() {
        return progress;
    }

    // Сеттеры с проверкой
    public void setName(String name) {
        if (name != null) {
            this.name = name;
        } else {
            System.out.println("Ошибка: имя проекта не может быть пустым");
        }
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public void setBudget(double budget) {
        if (budget >= 0) {
            this.budget = budget;
        } else {
            System.out.println("Ошибка: бюджет не может быть отрицательным");
            this.budget = 0;
        }
    }

    public void setProgress(int progress) {
        if (progress >= 0 && progress <= 100) {
            this.progress = progress;
        } else {
            System.out.println("Ошибка: прогресс должен быть от 0 до 100%");
        }
    }

    // Общий метод: обновить прогресс
    public void updateProgress(int percent) {
        setProgress(percent);
        System.out.println("Прогресс проекта '" + name + "' обновлен: " + progress + "%");
    }

    // Общий метод: информация о проекте
    public void displayInfo() {
        System.out.println("Проект: " + name);
        System.out.println("Дедлайн: " + deadline);
        System.out.println("Бюджет: $" + budget);
        System.out.println("Прогресс: " + progress + "%");
    }

    @Override
    public String toString() {
        return "Проект: " + name + " (прогресс: " + progress + "%)";
    }
}

