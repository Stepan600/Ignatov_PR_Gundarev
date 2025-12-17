package Lab12;

public class PolymorphismDemo {

    // МЕТОД ИЗ ПРАКТИЧЕСКОЙ РАБОТЫ (как в примере с loadProducts())
    // Принимает массив объектов базового типа AbstractProject
    public static void executeAllProjects(AbstractProject[] projects) {
        System.out.println("\n=== ВЫПОЛНЕНИЕ ВСЕХ ПРОЕКТОВ (ПОЛИМОРФИЗМ) ===");
        System.out.println("Метод executeAllProjects() принимает массив AbstractProject");
        System.out.println("Каждый элемент может быть объектом любого класса-наследника\n");

        for (int i = 0; i < projects.length; i++) {
            AbstractProject project = projects[i];
            System.out.println("\n--- Проект " + (i+1) + ": " + project.getName() + " ---");

            // ПОЛИМОРФИЗМ: один вызов метода, разное поведение
            // JVM определяет, какая версия метода должна быть выполнена
            project.executeWork();

            System.out.println("Тип объекта: " + project.getClass().getSimpleName());
        }

        System.out.println("\n Один и тот же вызов метода executeWork() приводит к разному поведению");
        System.out.println("Это и есть проявление полиморфизма");
    }

    // Другой пример полиморфизма - обновление прогресса всех проектов
    public static void updateAllProgress(AbstractProject[] projects, int percent) {
        System.out.println("\n=== ОБНОВЛЕНИЕ ПРОГРЕССА ВСЕХ ПРОЕКТОВ ===");
        for (AbstractProject project : projects) {
            System.out.print("Обновление прогресса для '" + project.getName() + "': ");
            project.updateProgress(percent); // Полиморфизм - общий метод
        }
    }

    // Третий пример - отображение информации о всех проектах
    public static void displayAllInfo(AbstractProject[] projects) {
        System.out.println("\n=== ИНФОРМАЦИЯ О ВСЕХ ПРОЕКТАХ ===");
        for (AbstractProject project : projects) {
            project.displayInfo(); // Полиморфизм - у каждого своя реализация
        }
    }

    public static void main(String[] args) {
        System.out.println("=== ЛАБОРАТОРНАЯ РАБОТА 12: ПОЛИМОРФИЗМ ===");
        System.out.println("Тема: Проект – сроки, участники, бюджет, прогресс");

        // Создаем массив объектов базового типа AbstractProject
        AbstractProject[] projects = new AbstractProject[4];


        // Каждый элемент - объект разных классов-наследников
        projects[0] = new ITProject("Разработка CRM системы", "2024-06-30", 50000, "Java/Spring/React");
        projects[1] = new ConstructionProject("Строительство жилого комплекса", "2024-12-31",
                2000000, "ул. Центральная, 10", 5000, "Многоквартирный дом");
        projects[2] = new ResearchProject("Исследование AI в медицине", "2024-09-15",
                150000, "Искусственный интеллект",
                "AI может улучшить диагностику заболеваний на 30%");
        projects[3] = new ITProject("Мобильное приложение для доставки", "2024-08-20",
                75000, "Kotlin/Swift/Node.js");

        // Добавляем участников в проекты
        System.out.println("\n=== ДОБАВЛЕНИЕ УЧАСТНИКОВ ===");
        projects[0].addParticipant("Иван Петров");
        projects[0].addParticipant("Анна Сидорова");

        projects[1].addParticipant("Сергей Иванов");
        projects[1].addParticipant("Мария Кузнецова");
        projects[1].addParticipant("Алексей Смирнов");

        projects[2].addParticipant("Доктор наук");
        projects[2].addParticipant("Лаборант");

        // 1. ВЫЗОВ МЕТОДА ИЗ ПРАКТИЧЕСКОЙ РАБОТЫ (как loadProducts())
        executeAllProjects(projects);

        // 2. Обновление прогресса всех проектов
        updateAllProgress(projects, 45);

        // 3. Отображение информации
        displayAllInfo(projects);

        // 4. Демонстрация специфичных методов через проверку типа
        System.out.println("\n=== ИСПОЛЬЗОВАНИЕ СПЕЦИФИЧНЫХ МЕТОДОВ ===");
        for (AbstractProject project : projects) {
            // Проверяем тип объекта
            if (project instanceof ITProject) {
                ITProject itProject = (ITProject) project;
                itProject.writeCode(1000);
                itProject.performTesting();
                itProject.deploy();

            } else if (project instanceof ConstructionProject) {
                ConstructionProject constructionProject = (ConstructionProject) project;
                constructionProject.obtainPermit();
                constructionProject.deliverMaterials(50);
                constructionProject.conductInspection();

            } else if (project instanceof ResearchProject) {
                ResearchProject researchProject = (ResearchProject) project;
                researchProject.conductExperiment();
                researchProject.conductExperiment();
                researchProject.analyzeResults();
                researchProject.publishPaper();
            }
            System.out.println();
        }

        // 5. Дополнительный пример полиморфизма - работа с бюджетом
        System.out.println("\n=== РАБОТА С БЮДЖЕТОМ ПРОЕКТОВ ===");
        double totalBudget = 0;
        for (AbstractProject project : projects) {
            System.out.println("Бюджет проекта '" + project.getName() + "': " + project.getBudget());
            totalBudget += project.getBudget();
        }
        System.out.println("ОБЩИЙ БЮДЖЕТ ВСЕХ ПРОЕКТОВ: " + totalBudget);

        // 6. Полиморфизм через полиморфные параметры
        System.out.println("\n=== ПОЛИМОРФИЗМ ЧЕРЕЗ ПАРАМЕТРЫ МЕТОДА ===");
        processProject(projects[0]);
        processProject(projects[1]);
        processProject(projects[2]);
    }

    // Метод, демонстрирующий полиморфизм через параметры
    public static void processProject(AbstractProject project) {
        System.out.println("\nОбработка проекта: " + project.getName());
        System.out.println("Дедлайн: " + project.getDeadline());
        System.out.println("Прогресс: " + project.getProgress() + "%");

        // Полиморфный вызов
        project.executeWork();
    }
}