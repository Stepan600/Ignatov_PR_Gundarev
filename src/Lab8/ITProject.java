package Lab8;

// Класс-наследник 1: ITProject
class ITProject extends Project {
    private String technologyStack;
    private int teamSize;

    public ITProject(String name, String deadline, double budget, String technologyStack, int teamSize) {
        super(name, deadline, budget);
        this.technologyStack = technologyStack;
        this.teamSize = teamSize;
    }

    // Геттеры и сеттеры
    public String getTechnologyStack() {
        return technologyStack;
    }

    public void setTechnologyStack(String technologyStack) {
        this.technologyStack = technologyStack;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public void setTeamSize(int teamSize) {
        if (teamSize > 0) {
            this.teamSize = teamSize;
        }
    }

    // Переопределение метода (полиморфизм)
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Технологический стек: " + technologyStack);
        System.out.println("Размер команды: " + teamSize + " человек");
    }

    // Специфический метод
    public void conductCodeReview() {
        System.out.println("Проведен код-ревью для проекта '" + getName() + "'");
    }
}
