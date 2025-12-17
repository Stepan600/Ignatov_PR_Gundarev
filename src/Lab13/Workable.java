package Lab13;

public interface Workable {
    // Абстрактный метод
    void performAction();

    // Default метод
    default void takeBreak() {
        System.out.println("Сотрудник берет перерыв");
    }

    // Static метод
    static int getWorkHours() {
        return 8;
    }
}
