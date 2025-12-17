package Lab13;

public class Developer extends Employee implements Workable {
    private String programmingLanguage;

    public Developer(String name, double baseSalary, String programmingLanguage) {
        super(name, baseSalary);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public void work() {
        System.out.println("Разработчик " + name + " пишет код на " + programmingLanguage);
    }

    @Override
    public double calculateSalary() {
        return baseSalary * 1.2; // 20% бонус для разработчиков
    }

    @Override
    public void performAction() {
        System.out.println("Разработчик " + name + " пишет код");
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ", Должность: Разработчик, Язык: " + programmingLanguage;
    }

    // Собственный метод
    public void writeCode() {
        System.out.println("Разработчик " + name + " пишет код на " + programmingLanguage);
    }
}
