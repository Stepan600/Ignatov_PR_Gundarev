package Lab15;

public class NestedClassesDemo {
    public static void main(String[] args) {
        // Создание объекта внешнего класса
        Company company = new Company("TechCorp", "Москва");

        // Демонстрация через метод внешнего класса
        company.demonstrateNestedClasses();

        System.out.println("\n=== Создание вложенных классов извне ===");

        // Создание внутреннего класса (требует экземпляр внешнего)
        Company.Department hrDepartment = company.new Department("HR Отдел");
        hrDepartment.addEmployee();
        hrDepartment.showCompanyInfo();

        // Создание статического вложенного класса (не требует экземпляр внешнего)
        Company.EmployeeStatistics stats = new Company.EmployeeStatistics();
        stats.addEmployees(100);
        System.out.println("Статистика: " + stats.getTotalEmployees() + " сотрудников");

        // Демонстрация различий в доступе
        System.out.println("\n=== Различия в доступе ===");

        // Внутренний класс имеет доступ к полям внешнего
        System.out.println("Внутренний класс имеет доступ к companyName: " +
                hrDepartment.getFullDepartmentName());

        // Статический класс работает независимо
        System.out.println("Статический класс независим от экземпляра Company");
    }
}
