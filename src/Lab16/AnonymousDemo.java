package Lab16;

import Lab17.Project;
import Lab17.ProjectStatus;

public class AnonymousDemo {

    public static void main(String[] args) {
        System.out.println("=== ДЕМОНСТРАЦИЯ АНОНИМНЫХ КЛАССОВ ===\n");

        // Создание проекта для тестирования
        Project project = new Project("Разработка CRM системы",
                "2024-01-15", "2024-06-30", 50000, ProjectStatus.ACTIVE);

        // 1. Анонимный класс, реализующий интерфейс
        System.out.println("1. Анонимный класс, реализующий интерфейс:");
        ProjectEvaluator evaluator = new ProjectEvaluator() {
            private String result;

            @Override
            public void evaluate(Project project) {
                if (project.getBudget() > 30000) {
                    result = "Крупный проект";
                } else {
                    result = "Малый проект";
                }
                System.out.println("Оценка проекта: " + project.getName());
            }

            @Override
            public String getEvaluationResult() {
                return result;
            }
        };

        evaluator.evaluate(project);
        System.out.println("Результат оценки: " + evaluator.getEvaluationResult());

        // 2. Анонимный класс, наследующий от абстрактного класса
        System.out.println("\n2. Анонимный класс, наследующий от абстрактного класса:");
        ProjectProcessor processor = new ProjectProcessor() {
            @Override
            void process(Project project) {
                logProcessing();
                System.out.println("Обработка проекта: " + project.getName());
                System.out.println("Бюджет: " + project.getBudget());
                System.out.println("Статус: " + project.getStatus());
            }
        };

        processor.process(project);

        // 3. Передача анонимного объекта в метод
        System.out.println("\n3. Передача анонимного объекта в метод:");
        processWithAnonymous(new ProjectEvaluator() {
            @Override
            public void evaluate(Project project) {
                System.out.println("Анонимная оценка проекта: " + project.getName());
            }

            @Override
            public String getEvaluationResult() {
                return "Анонимная оценка завершена";
            }
        }, project);

        // 4. Сравнение с обычной реализацией интерфейса
        System.out.println("\n4. Сравнение с обычной реализацией:");
        ProjectEvaluator regularEvaluator = new RegularEvaluator();
        regularEvaluator.evaluate(project);

        // 5. Функциональный интерфейс и лямбда-выражение
        System.out.println("\n5. Функциональный интерфейс и лямбда:");

        // Функциональный интерфейс (только один метод)
        @FunctionalInterface
        interface SimpleValidator {
            boolean validate(Project project);
        }

        // Анонимный класс
        SimpleValidator anonymousValidator = new SimpleValidator() {
            @Override
            public boolean validate(Project project) {
                return project.getBudget() > 0;
            }
        };

        // Лямбда-выражение (эквивалент анонимного класса)
        SimpleValidator lambdaValidator = p -> p.getBudget() > 0;

        System.out.println("Анонимный класс: " + anonymousValidator.validate(project));
        System.out.println("Лямбда: " + lambdaValidator.validate(project));

        System.out.println("\n=== ДЕМОНСТРАЦИЯ ЗАВЕРШЕНА ===");
    }

    // Метод для демонстрации передачи анонимного объекта
    private static void processWithAnonymous(ProjectEvaluator evaluator, Project project) {
        evaluator.evaluate(project);
        System.out.println(evaluator.getEvaluationResult());
    }
}

