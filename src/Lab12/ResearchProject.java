package Lab12;

// Класс для исследовательских проектов
public class ResearchProject extends AbstractProject {
    private String researchField;
    private int experimentsCount;
    private boolean hasResults;
    private String hypothesis;

    public ResearchProject(String name, String deadline, double budget,
                           String researchField, String hypothesis) {
        super(name, deadline, budget);
        this.researchField = researchField;
        this.hypothesis = hypothesis;
        this.experimentsCount = 0;
        this.hasResults = false;
    }

    // Переопределение абстрактного метода executeWork()
    @Override
    public void executeWork() {
        System.out.println("Выполнение исследовательского проекта: " + name);
        System.out.println("Область исследования: " + researchField);
        System.out.println("Гипотеза: " + hypothesis);
        System.out.println("Этапы работы:");
        System.out.println("1. Постановка задачи");
        System.out.println("2. Обзор литературы");
        System.out.println("3. Планирование экспериментов");
        System.out.println("4. Проведение экспериментов");
        System.out.println("5. Анализ результатов");
        System.out.println("6. Формулировка выводов");

        System.out.println("Проведено экспериментов: " + experimentsCount);

        if (hasResults) {
            System.out.println("✓ Результаты получены и проанализированы");
        } else {
            System.out.println("✗ Результаты еще не получены");
        }
    }

    // Переопределение метода displayInfo()
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Тип проекта: Исследовательский");
        System.out.println("Область исследования: " + researchField);
        System.out.println("Гипотеза: " + hypothesis);
        System.out.println("Проведено экспериментов: " + experimentsCount);
        System.out.println("Результаты: " + (hasResults ? "получены" : "в процессе"));
        System.out.println("==============================");
    }

    // Специфичные методы для исследовательского проекта
    public void conductExperiment() {
        experimentsCount++;
        System.out.println("Проведен эксперимент №" + experimentsCount + " для проекта '" + name + "'");
    }

    public void analyzeResults() {
        hasResults = true;
        System.out.println("Результаты проекта '" + name + "' проанализированы");
    }

    public void publishPaper() {
        System.out.println("Научная статья по проекту '" + name + "' опубликована");
    }

    // Геттеры
    public String getResearchField() { return researchField; }
    public int getExperimentsCount() { return experimentsCount; }
    public boolean hasResults() { return hasResults; }
    public String getHypothesis() { return hypothesis; }
}