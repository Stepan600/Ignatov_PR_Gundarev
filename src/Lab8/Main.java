package Lab8;

public class Main {
    public static void main(String[] args) {
        // Создаем объекты разных классов
        Project generalProject = new Project("Общий проект", "2024-12-31", 50000);
        ITProject itProject = new ITProject("Веб-приложение", "2024-10-15", 75000, "Java/Spring/React", 8);
        ConstructionProject11 constructionProject = new ConstructionProject11("Жилой комплекс", "2025-06-30", 2000000, "ул. Строителей, 10", 1500);

        generalProject.setBudget(100);

        // Демонстрация инкапсуляции
        System.out.println("Демонстрация инкапсуляции\n");

        // Попытка установить некорректные данные
        generalProject.setBudget(-1000); // Вызовет ошибку
        generalProject.setProgress(150); // Вызовет ошибку

        System.out.println("\nТекущий бюджет проекта: $" + generalProject.getBudget());

        // Демонстрация наследования
        System.out.println("\nДемонстрация наследования\n");

        // Методы базового класса доступны наследникам
        itProject.setProgress(45);
        constructionProject.setProgress(15);
        System.out.println("Прогресс IT проекта: " + itProject.getProgress() + "%");
        System.out.println("Прогресс строительного проекта: " + constructionProject.getProgress() + "%");
        System.out.println("Наследование работает: оба класса используют метод setProgress() от родителя!");

        // Демонстрация полиморфизма
        System.out.println("\nДемонстрация полиморфизма\n");

        Project[] projects = new Project[3];
        projects[0] = generalProject;
        projects[1] = itProject;          // ITProject IS-A Project
        projects[2] = constructionProject; // ConstructionProject IS-A Project

        // Вызов переопределенных методов для всех объектов
        for (Project p : projects) {
            System.out.println("--- Информация о проекте ---");
            p.displayInfo(); // Полиморфизм: вызовется соответствующий метод
            System.out.println();
        }

        // Специфические методы каждого класса
        System.out.println("Специфические методы классов\n");

        itProject.conductCodeReview(); // Метод только для ITProject
        constructionProject.obtainPermit(); // Метод только для ConstructionProject

        // Обновление прогресса с учетом специфики ConstructionProject
        System.out.println("\nОбновление прогресса строительного проекта.\n");
        constructionProject.updateProgress(20);

        // Демонстрация toString()
        System.out.println("\ntoString() всех объектов\n");
        for (Project p : projects) {
            System.out.println(p.toString());
        }
    }
}
