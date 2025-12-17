package Lab10;

public abstract class WorkProject extends Project {
    protected int duration;

    public WorkProject(int id, String name, int duration) {
        super(id, name);
        this.duration = duration;
    }

    // Реализация абстрактного метода родителя
    @Override
    public void calculateBudget() {
        System.out.println("Базовый бюджет: " + (duration * 1000));
    }

    // Новый абстрактный метод
    public abstract void assignTeam();
}

