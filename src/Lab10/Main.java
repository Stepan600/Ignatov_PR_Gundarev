package Lab10;

public class Main {
    public static void main(String[] args) {
        // Создание проекта
        ITProject project = new ITProject(
                Project.generateId(),
                "Разработка сайта",
                4
        );

        // Использование методов
        project.displayInfo();
        project.assignTeam();
        project.calculateBudget();
        project.showTeam();  // Демонстрация добавленного метода
    }
}
