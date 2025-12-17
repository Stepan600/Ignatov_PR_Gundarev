package Lab15;

public class Company {
    private String companyName;
    private String location;

    public Company(String companyName, String location) {
        this.companyName = companyName;
        this.location = location;
    }

    // Внутренний (inner) класс
    public class Department {
        private String name;
        private int employeeCount;

        public Department(String name) {
            this.name = name;
            this.employeeCount = 0;
        }

        public void addEmployee() {
            employeeCount++;
            System.out.println("В отдел " + name + " добавлен сотрудник. Всего: " + employeeCount);
        }

        public void showCompanyInfo() {
            // Внутренний класс имеет доступ к полям внешнего класса
            System.out.println("Отдел: " + name);
            System.out.println("Компания: " + companyName + ", Местоположение: " + location);
        }

        public String getFullDepartmentName() {
            // Использование OuterClass.this для обращения к внешнему классу
            return Company.this.companyName + " - " + name;
        }
    }

    // Статический вложенный (static nested) класс
    public static class EmployeeStatistics {
        private int totalEmployees;

        public EmployeeStatistics() {
            this.totalEmployees = 0;
        }

        public void addEmployees(int count) {
            totalEmployees += count;
        }

        public int getTotalEmployees() {
            return totalEmployees;
        }

        public static void showStatisticsInfo() {
            System.out.println("Класс для статистики сотрудников");
            // Не имеет доступа к нестатическим полям Company
            // System.out.println(companyName); // Ошибка компиляции
        }
    }

    // Геттеры
    public String getCompanyName() { return companyName; }
    public String getLocation() { return location; }

    // Метод для демонстрации работы вложенных классов
    public void demonstrateNestedClasses() {
        System.out.println("\n=== Демонстрация внутренних классов ===");

        // Создание объекта внутреннего класса
        Department itDepartment = new Department("IT Отдел");
        itDepartment.addEmployee();
        itDepartment.addEmployee();
        itDepartment.showCompanyInfo();
        System.out.println("Полное название отдела: " + itDepartment.getFullDepartmentName());

        // Создание объекта статического вложенного класса
        EmployeeStatistics statistics = new EmployeeStatistics();
        statistics.addEmployees(50);
        System.out.println("Всего сотрудников в компании: " + statistics.getTotalEmployees());

        // Вызов статического метода
        EmployeeStatistics.showStatisticsInfo();
    }
}
