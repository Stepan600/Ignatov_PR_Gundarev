package Lab13;

public abstract class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    // Абстрактный метод (будет реализован в наследниках)
    public abstract void work();

    // Обычный неабстрактный метод
    public String getDetails() {
        return "Сотрудник: " + name + ", Базовая зарплата: " + baseSalary;
    }

    // Статический метод
    public static boolean isValidSalary(double salary) {
        return salary > 0;
    }

    // Геттеры
    public String getName() { return name; }
    public double getBaseSalary() { return baseSalary; }

    // Абстрактный метод для расчета зарплаты
    public abstract double calculateSalary();
}
