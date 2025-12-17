package Lab12;

// Класс для строительных проектов
public class ConstructionProject extends AbstractProject {
    private String location;
    private double area; // площадь в кв.м
    private String buildingType;
    private boolean hasPermit;
    private int materialsDelivered; // количество доставленных материалов

    public ConstructionProject(String name, String deadline, double budget,
                               String location, double area, String buildingType) {
        super(name, deadline, budget);
        this.location = location;
        this.area = area;
        this.buildingType = buildingType;
        this.hasPermit = false;
        this.materialsDelivered = 0;
    }

    // Переопределение абстрактного метода executeWork()
    @Override
    public void executeWork() {
        System.out.println("Выполнение строительного проекта: " + name);
        System.out.println("Местоположение: " + location);
        System.out.println("Тип здания: " + buildingType);
        System.out.println("Площадь: " + area + " кв.м");
        System.out.println("Этапы работы:");
        System.out.println("1. Подготовка участка");
        System.out.println("2. Заливка фундамента");
        System.out.println("3. Возведение стен");
        System.out.println("4. Кровельные работы");
        System.out.println("5. Отделочные работы");

        if (!hasPermit) {
            System.out.println("⚠ ВНИМАНИЕ: отсутствуют разрешительные документы!");
        }

        System.out.println("Доставлено материалов: " + materialsDelivered + " единиц");
    }

    // Переопределение метода displayInfo()
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Тип проекта: Строительный");
        System.out.println("Местоположение: " + location);
        System.out.println("Площадь: " + area + " кв.м");
        System.out.println("Тип здания: " + buildingType);
        System.out.println("Разрешения: " + (hasPermit ? "получены" : "отсутствуют"));
        System.out.println("Доставлено материалов: " + materialsDelivered);
        System.out.println("==============================");
    }

    // Специфичные методы для строительного проекта
    public void obtainPermit() {
        hasPermit = true;
        System.out.println("Получены все разрешения для проекта '" + name + "'");
    }

    public void deliverMaterials(int quantity) {
        materialsDelivered += quantity;
        System.out.println("Доставлено " + quantity + " единиц материалов для проекта '" + name + "'");
        System.out.println("Всего материалов: " + materialsDelivered);
    }

    public void conductInspection() {
        System.out.println("Проведена проверка безопасности на объекте '" + name + "'");
    }

    // Геттеры
    public String getLocation() { return location; }
    public double getArea() { return area; }
    public String getBuildingType() { return buildingType; }
    public boolean hasPermit() { return hasPermit; }
    public int getMaterialsDelivered() { return materialsDelivered; }
}