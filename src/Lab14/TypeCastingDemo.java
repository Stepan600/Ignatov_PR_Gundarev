package Lab14;

import Lab13.Employee;
import Lab13.Manager;
import Lab13.Developer;
import Lab13.Workable;

public class TypeCastingDemo {
    public static void main(String[] args) {
        System.out.println("=== ВОСХОДЯЩЕЕ ПРИВЕДЕНИЕ (Upcasting) ===");

        // Восходящее приведение: объект дочернего класса присваивается переменной родителя
        Manager manager = new Manager("Иван Петров", 5000, "IT");
        Employee emp1 = manager; // Автоматическое приведение
        Workable workable1 = manager; // Приведение к типу интерфейса

        emp1.work(); // Доступны только методы Employee
        System.out.println("Зарплата: " + emp1.calculateSalary());

        System.out.println("\n=== НИСХОДЯЩЕЕ ПРИВЕДЕНИЕ (Downcasting) ===");

        // Нисходящее приведение с проверкой instanceof
        if (emp1 instanceof Manager) {
            Manager castedManager = (Manager) emp1; // Явное приведение
            castedManager.manageTeam(); // Теперь доступны методы Manager
        }

        System.out.println("\n=== ДЕМОНСТРАЦИЯ С ПОМОЩЬЮ instanceof ===");

        Employee[] employees = {
                new Manager("Анна Сидорова", 5500, "HR"),
                new Developer("Сергей Иванов", 3000, "Java"),
                new Manager("Мария Кузнецова", 5200, "Marketing")
        };

        for (Employee emp : employees) {
            System.out.println("\nПроверка объекта: " + emp.getName());

            if (emp instanceof Manager) {
                Manager m = (Manager) emp;
                System.out.println("Это менеджер отдела: " + m.getDetails());
                m.manageTeam();
            } else if (emp instanceof Developer) {
                Developer d = (Developer) emp;
                System.out.println("Это разработчик: " + d.getDetails());
                d.writeCode();
            }
        }

        System.out.println("\n=== ОПАСНОЕ ПРИВЕДЕНИЕ (ClassCastException) ===");

        try {
            // Попытка некорректного приведения
            Employee emp2 = new Developer("Олег Васильев", 2800, "Python");
            Manager wrongCast = (Manager) emp2; // Вызовет ClassCastException
        } catch (ClassCastException e) {
            System.out.println("Ошибка приведения типов: " + e.getMessage());
            System.out.println("Нельзя привести Developer к Manager");
        }

        System.out.println("\n=== ПРИВЕДЕНИЕ К ИНТЕРФЕЙСУ ===");

        // Приведение к интерфейсу
        Developer dev = new Developer("Елена Смирнова", 3200, "JavaScript");
        Workable workableDev = dev; // Приведение к интерфейсу

        workableDev.performAction();
        workableDev.takeBreak();

        // Обратное приведение
        if (workableDev instanceof Developer) {
            Developer originalDev = (Developer) workableDev;
            originalDev.writeCode();
        }
    }
}