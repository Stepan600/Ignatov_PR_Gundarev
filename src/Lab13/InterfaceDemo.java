package Lab13;

import Lab13.Employee;
import Lab13.Manager;
import Lab13.Developer;
import Lab13.Workable;

public class InterfaceDemo {
    public static void main(String[] args) {
        // Создание объектов разных типов
        Employee emp1 = new Manager("Иван Петров", 5000, "IT");
        Manager manager = new Manager("Анна Сидорова", 5500, "HR");
        Workable workable = new Developer("Сергей Иванов", 3000, "Java");

        // Демонстрация наследования и полиморфизма

        System.out.println("=== Вызов методов через переменную типа абстрактного класса ===");
        emp1.work();
        System.out.println(emp1.getDetails());
        System.out.println("Зарплата: " + emp1.calculateSalary());

        System.out.println("\n=== Вызов методов через переменную конкретного класса ===");
        manager.work();
        manager.manageTeam(); // Специфичный метод
        manager.performAction();
        manager.takeBreak(); // Default метод интерфейса

        System.out.println("\n=== Вызов методов через переменную типа интерфейса ===");
        workable.performAction();
        workable.takeBreak(); // Default метод

        // Вызов static методов
        System.out.println("\n=== Static методы ===");
        System.out.println("Рабочие часы: " + Workable.getWorkHours());
        System.out.println("Валидная зарплата? " + Employee.isValidSalary(5000));

        // Полиморфизм: один и тот же метод ведет себя по-разному
        System.out.println("\n=== Демонстрация полиморфизма ===");
        Employee[] employees = {
                new Manager("Олег Васильев", 6000, "Finance"),
                new Developer("Елена Смирнова", 3200, "Python")
        };

        for (Employee emp : employees) {
            emp.work(); // Разное поведение в зависимости от реального типа
        }
    }
}
