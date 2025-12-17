package Lab21;


import Lab21.ProjectValidator;
import Lab17.ProjectStatus;
import Lab17.Project;
import Lab18.ProjectContainer;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionLab {
    private static Scanner scanner = new Scanner(System.in);
    private static ProjectContainer<Project> projectContainer = new ProjectContainer<>("Мои проекты");

    public static void main(String[] args) {
        System.out.println("=== ЛАБОРАТОРНАЯ РАБОТА: ОБРАБОТКА ИСКЛЮЧЕНИЙ ===");
        System.out.println("Демонстрация использования try-catch для обработки исключений\n");

        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("\nВыберите действие: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // очистка буфера

                switch (choice) {
                    case 1 -> createProjectWithValidation();
                    case 2 -> viewProjects();
                    case 3 -> changeProjectStatus();
                    case 4 -> searchProjectById();
                    case 5 -> demonstrateMultipleExceptions();
                    case 6 -> demonstrateExceptionChaining();
                    case 7 -> demonstrateInputMismatch();
                    case 0 -> {
                        System.out.println("Завершение программы...");
                        running = false;
                    }
                    default -> System.out.println("Неверный выбор. Попробуйте снова.");
                }

            } catch (InputMismatchException e) {
                System.err.println("Ошибка: Введено не число! Пожалуйста, введите цифру.");
                scanner.nextLine(); // очистка некорректного ввода
            } catch (Exception e) {
                System.err.println("Неожиданная ошибка: " + e.getMessage());
            }

            System.out.println("\n" + "=".repeat(50));
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\nМЕНЮ:");
        System.out.println("1. Создать проект (с проверкой данных)");
        System.out.println("2. Просмотреть все проекты");
        System.out.println("3. Изменить статус проекта");
        System.out.println("4. Найти проект по ID");
        System.out.println("5. Демонстрация обработки нескольких исключений");
        System.out.println("6. Демонстрация цепочки исключений");
        System.out.println("7. Демонстрация InputMismatchException");
        System.out.println("0. Выход");
    }

    // 1. Создание проекта с обработкой исключений
    private static void createProjectWithValidation() {
        System.out.println("\n--- СОЗДАНИЕ НОВОГО ПРОЕКТА ---");

        try {
            System.out.print("Введите название проекта: ");
            String name = scanner.nextLine();

            System.out.print("Введите бюджет проекта: ");
            double budget = Double.parseDouble(scanner.nextLine());

            System.out.print("Введите дату начала (ГГГГ-ММ-ДД): ");
            String startDate = scanner.nextLine();

            System.out.print("Введите дату окончания (ГГГГ-ММ-ДД): ");
            String endDate = scanner.nextLine();

            // Проверка данных с помощью валидатора
            System.out.println("\nПроверка введенных данных...");

            try {
                ProjectValidator.validateProjectName(name);
                System.out.println("✓ Название проекта корректно");

                ProjectValidator.validateBudget(budget, name);
                System.out.println("✓ Бюджет проекта корректный");

                ProjectValidator.validateDates(startDate, endDate, name);
                System.out.println("✓ Даты проекта корректны");

                // Создание проекта
                Project project = new Project(name, startDate, endDate, budget);
                projectContainer.addProject(project);
                System.out.println("\n✅ Проект успешно создан и добавлен!");
                System.out.println(project);

            } catch (InvalidBudgetException e) {
                System.err.println("\n❌ Ошибка бюджета: " + e.getMessage());
                System.out.println("Допустимый диапазон: 1000 - 1000000");

            } catch (InvalidDateException e) {
                System.err.println("\n❌ Ошибка дат: " + e.getMessage());
                System.out.println("Требования к датам:");
                System.out.println("- Формат: ГГГГ-ММ-ДД");
                System.out.println("- Дата начала не может быть в прошлом");
                System.out.println("- Проект не может длиться более 2 лет");
                System.out.println("- Дата начала должна быть раньше даты окончания");

            } catch (ProjectException e) {
                System.err.println("\n❌ Ошибка проекта: " + e.getMessage());
            }

        } catch (NumberFormatException e) {
            System.err.println("\n❌ Ошибка: Некорректный формат числа для бюджета!");
            System.out.println("Введите число, например: 50000 или 100000.5");

        } catch (Exception e) {
            System.err.println("\n❌ Неожиданная ошибка: " + e.getMessage());
        }
    }

    // 2. Просмотр проектов
    private static void viewProjects() {
        System.out.println("\n--- СПИСОК ПРОЕКТОВ ---");

        if (projectContainer.getProjects().isEmpty()) {
            System.out.println("Нет созданных проектов.");
            return;
        }

        for (Project project : projectContainer.getProjects()) {
            System.out.println(project);
        }

        System.out.printf("\nВсего проектов: %d, Общий бюджет: %.2f\n",
                projectContainer.getProjects(), projectContainer.calculateTotalBudget());
    }

    // 3. Изменение статуса проекта с обработкой исключений
    private static void changeProjectStatus() {
        System.out.println("\n--- ИЗМЕНЕНИЕ СТАТУСА ПРОЕКТА ---");

        if (projectContainer.getProjects().isEmpty()) {
            System.out.println("Нет проектов для изменения.");
            return;
        }

        viewProjects();

        try {
            System.out.print("\nВведите ID проекта для изменения статуса: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            Project project = projectContainer.getProject(id);

            if (project == null) {
                throw new ProjectNotFoundException("Проект не найден", id);
            }

            System.out.println("\nВыбран проект: " + project.getName());
            System.out.println("Текущий статус: " + project.getStatus().getDisplayName());

            System.out.println("\nДоступные статусы:");
            for (ProjectStatus status : ProjectStatus.values()) {
                System.out.printf("- %s (%s)\n", status.name(), status.getDisplayName());
            }

            System.out.print("\nВведите новый статус (на английском): ");
            String statusInput = scanner.nextLine().toUpperCase();

            try {
                ProjectStatus newStatus = ProjectStatus.valueOf(statusInput);

                // Проверка возможности изменения статуса
                try {
                    ProjectValidator.validateStatusChange(
                            project.getStatus(), newStatus, project.getName());

                    project.changeStatus(newStatus);
                    System.out.println("\n✅ Статус успешно изменен на: " + newStatus.getDisplayName());

                } catch (InvalidStatusChangeException e) {
                    System.err.println("\n❌ Ошибка изменения статуса: " + e.getMessage());
                    System.out.println("Невозможно изменить статус с '" +
                            project.getStatus().getDisplayName() + "' на '" +
                            newStatus.getDisplayName() + "'");
                }

            } catch (IllegalArgumentException e) {
                System.err.println("\n❌ Ошибка: Неверное название статуса!");
                System.out.println("Введите одно из: PLANNED, ACTIVE, SUSPENDED, FINISHED, CANCELLED");
            }

        } catch (InputMismatchException e) {
            System.err.println("\n❌ Ошибка: Введите числовой ID проекта!");
            scanner.nextLine();
        } catch (ProjectNotFoundException e) {
            System.err.println("\n❌ Ошибка: " + e.getMessage());
        }
    }

    // 4. Поиск проекта по ID с обработкой исключений
    private static void searchProjectById() {
        System.out.println("\n--- ПОИСК ПРОЕКТА ПО ID ---");

        try {
            System.out.print("Введите ID проекта: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            Project project = projectContainer.getProject(id);

            if (project == null) {
                throw new ProjectNotFoundException("Проект не найден", id);
            }

            System.out.println("\n✅ Найден проект:");
            System.out.println(project);

        } catch (InputMismatchException e) {
            System.err.println("\n❌ Ошибка: ID должен быть целым числом!");
            scanner.nextLine();
        } catch (ProjectNotFoundException e) {
            System.err.println("\n❌ Ошибка: " + e.getMessage());
        }
    }

    // 5. Демонстрация обработки нескольких типов исключений
    private static void demonstrateMultipleExceptions() {
        System.out.println("\n--- ДЕМОНСТРАЦИЯ ОБРАБОТКИ НЕСКОЛЬКИХ ИСКЛЮЧЕНИЙ ---");

        Object[][] testCases = {
                {"", "2024-01-01", "2024-12-31", 50000.0}, // Пустое имя
                {"Короткий", "2024-01-01", "2024-12-31", 500.0}, // Малый бюджет
                {"Проект с огромным бюджетом", "2024-01-01", "2024-12-31", 2000000.0}, // Большой бюджет
                {"Проект", "2024-13-01", "2024-12-31", 50000.0}, // Неверная дата
                {"Проект", "2023-01-01", "2024-12-31", 50000.0}, // Дата в прошлом
                {"Долгий проект", "2024-01-01", "2028-12-31", 50000.0}, // Слишком долгий
                {"Нормальный проект", "2024-06-01", "2024-12-31", 50000.0} // Корректный
        };

        for (int i = 0; i < testCases.length; i++) {
            String name = (String) testCases[i][0];
            String startDate = (String) testCases[i][1];
            String endDate = (String) testCases[i][2];
            double budget = (Double) testCases[i][3];

            System.out.printf("\nТест %d: Создание проекта '%s'%n", i + 1,
                    name.isEmpty() ? "(без имени)" : name);

            try {
                // Пытаемся проверить проект
                ProjectValidator.validateProjectName(name);
                ProjectValidator.validateBudget(budget, name);
                ProjectValidator.validateDates(startDate, endDate, name);

                System.out.println("   ✅ Все проверки пройдены успешно");

            } catch (InvalidBudgetException e) {
                System.err.println("   ❌ InvalidBudgetException: " + e.getMessage());
            } catch (InvalidDateException e) {
                System.err.println("   ❌ InvalidDateException: " + e.getMessage());
            } catch (ProjectException e) {
                System.err.println("   ❌ ProjectException: " + e.getMessage());
            }
        }

        System.out.println("\nВывод: Разные типы исключений обрабатываются в отдельных catch-блоках.");
    }

    // 6. Демонстрация цепочки исключений
    private static void demonstrateExceptionChaining() {
        System.out.println("\n--- ДЕМОНСТРАЦИЯ ЦЕПОЧКИ ИСКЛЮЧЕНИЙ ---");

        System.out.println("Ситуация: Парсинг данных из внешнего источника...");

        try {
            // Имитируем получение данных из файла/сети
            String externalData = "некорректное_число";

            System.out.println("Получены данные: " + externalData);
            System.out.println("Попытка преобразования в число...");

            try {
                double value = Double.parseDouble(externalData);
                System.out.println("Результат: " + value);

            } catch (NumberFormatException originalException) {
                System.err.println("Внутренняя ошибка: " + originalException.getMessage());

                // Создаем бизнес-исключение с причиной
                InvalidBudgetException businessException = new InvalidBudgetException(
                        "Невозможно прочитать бюджет из внешнего источника",
                        "Импортированный проект", 0);

                businessException.initCause(originalException);
                throw businessException;
            }

        } catch (InvalidBudgetException e) {
            System.err.println("\n❌ Поймано бизнес-исключение: " + e.getClass().getSimpleName());
            System.err.println("Сообщение: " + e.getMessage());

            if (e.getCause() != null) {
                System.err.println("Причина (исходное исключение): " + e.getCause().getMessage());
                System.err.println("Тип причины: " + e.getCause().getClass().getSimpleName());
            }

            System.out.println("\nПреимущества цепочки исключений:");
            System.out.println("1. Сохраняем информацию о первоначальной ошибке");
            System.out.println("2. Преобразуем технические ошибки в бизнес-логику");
            System.out.println("3. Упрощаем отладку сложных сценариев");
        }
    }

    // 7. Демонстрация InputMismatchException
    private static void demonstrateInputMismatch() {
        System.out.println("\n--- ДЕМОНСТРАЦИЯ InputMismatchException ---");

        System.out.println("Введите два числа для деления:");

        while (true) {
            try {
                System.out.print("Первое число (делимое): ");
                double num1 = scanner.nextDouble();

                System.out.print("Второе число (делитель): ");
                double num2 = scanner.nextDouble();
                scanner.nextLine(); // очистка буфера

                if (num2 == 0) {
                    System.err.println("Ошибка: Деление на ноль!");
                    continue;
                }

                double result = num1 / num2;
                System.out.printf("Результат: %.2f / %.2f = %.2f\n", num1, num2, result);
                break;

            } catch (InputMismatchException e) {
                System.err.println("❌ Ошибка: Введите число, а не текст!");
                scanner.nextLine(); // очистка некорректного ввода
                System.out.println("Попробуйте снова...\n");
            }
        }
    }
}
