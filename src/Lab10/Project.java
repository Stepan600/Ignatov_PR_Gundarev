package Lab10;

public abstract class Project {
    protected int id;
    protected String name;

    public Project(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Обычный метод
    public void displayInfo() {
        System.out.println("Проект №" + id + ": " + name);
    }

    // Абстрактный метод
    public abstract void calculateBudget();

    // Статический метод
    public static int generateId() {
        return (int) (Math.random() * 1000);
    }
}

