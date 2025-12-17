package Lab10;

public class ITProject extends WorkProject {
    private String[] team;

    public ITProject(int id, String name, int duration) {
        super(id, name, duration);
    }

    @Override
    public void assignTeam() {
        team = new String[]{"Программист", "Тестировщик"};
    }

    @Override
    public void calculateBudget() {
        super.calculateBudget();
        System.out.println("Итоговый бюджет: " + (duration * 1500));
    }

    // Добавленный метод для демонстрации команды
    public void showTeam() {
        System.out.println("Команда проекта:");
        for (String member : team) {
            System.out.println("- " + member);
        }
    }
}

