package Lab8;

// Класс-наследник 2: ConstructionProject
class ConstructionProject11 extends Project {
    private String location;
    private double area; // площадь в кв.м
    private boolean hasPermit;

    public ConstructionProject11(String name, String deadline, double budget, String location, double area) {
        super(name, deadline, budget);
        this.location = location;
        this.area = area;
        this.hasPermit = false;
    }

    // Геттеры и сеттеры
    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        if (area > 0) {
            this.area = area;
        }
    }

    public boolean hasPermit() {
        return hasPermit;
    }

    // Переопределение метода (полиморфизм)
    @Override
    public void updateProgress(int percent) {
        if (!hasPermit && percent > 0) {
            System.out.println("Внимание: проект '" + getName() + "' не имеет разрешения на строительство!");
        }
        super.updateProgress(percent);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Местоположение: " + location);
        System.out.println("Площадь: " + area + " кв.м");
        System.out.println("Разрешение: " + (hasPermit ? "получено" : "отсутствует"));
    }

    // Специфический метод
    public void obtainPermit() {
        hasPermit = true;
        System.out.println("Получено разрешение на строительство для проекта '" + getName() + "'");
    }
}
