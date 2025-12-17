package Lab13;

public class Manager extends Employee implements Workable {
    private String department;

    public Manager(String name, double baseSalary, String department) {
        super(name, baseSalary);
        this.department = department;
    }

    @Override
    public void work() {
        System.out.println("Менеджер " + name + " управляет отделом " + department);
    }

    @Override
    public double calculateSalary() {
        return baseSalary * 1.3; // 30% бонус для менеджеров
    }

    @Override
    public void performAction() {
        System.out.println("Менеджер " + name + " проводит совещание");
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ", Должность: Менеджер, Отдел: " + department;
    }

    // Собственный метод
    public void manageTeam() {
        System.out.println("Менеджер " + name + " управляет командой");
    }
}
