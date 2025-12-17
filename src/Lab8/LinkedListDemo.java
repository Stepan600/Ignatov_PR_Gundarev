package Lab8;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        System.out.println("ЛАБОРАТОРНАЯ 11: LINKEDLIST\n");

        // 1. Создание списка и добавление 5-7 объектов
        System.out.println("1. СОЗДАНИЕ СПИСКА И ДОБАВЛЕНИЕ ОБЪЕКТОВ:");
        LinkedList<Project> projectList = new LinkedList<>();

        // Используем add() для добавления в конец
        projectList.add(new Project("Общий проект 1", "2024-12-31", 50000));
        projectList.add(new ITProject("Веб-приложение", "2024-10-15", 75000, "Java/Spring/React", 8));
        projectList.add(new ConstructionProject11("Жилой комплекс", "2025-06-30", 2000000, "ул. Строителей, 10", 1500));
        projectList.add(new Project("Общий проект 2", "2024-11-30", 30000));
        Iterator<Project> iterator = projectList.iterator();
        while (iterator.hasNext()) {
            Project project = iterator.next();
            if (project.getBudget() < 100000) {
                iterator.remove();
            }
        }
        System.out.println(iterator);

        // Используем addFirst() для добавления в начало
        projectList.addFirst(new ITProject("Мобильное приложение", "2024-09-30", 50000, "Kotlin/Swift", 5));

        // Используем addLast() для добавления в конец
        projectList.addLast(new ConstructionProject11("Торговый центр", "2025-12-31", 5000000, "пр. Ленина, 25", 5000));

        // Добавим еще один элемент
        projectList.add(new ITProject("Система аналитики", "2024-08-20", 120000, "Python/Django/PostgreSQL", 12));

        System.out.println("Список создан. Всего проектов: " + projectList.size());

        // 2. Вывод всего списка в консоль
        System.out.println("\n2. ВЫВОД ВСЕГО СПИСКА:");
        printProjectList(projectList);

        // 3. Добавление элемента в начало и конец
        System.out.println("\n3. ДОБАВЛЕНИЕ ЭЛЕМЕНТОВ В НАЧАЛО И КОНЕЦ:");

        System.out.println("Добавляем IT проект в начало списка...");
        projectList.addFirst(new ITProject("CRM система", "2024-07-15", 80000, "C#/.NET/Angular", 10));

        System.out.println("Добавляем строительный проект в конец списка...");
        projectList.addLast(new ConstructionProject11("Стадион", "2025-08-30", 3000000, "ул. Спортивная, 1", 10000));

        System.out.println("\nСписок после добавления:");
        printProjectList(projectList);

        // 4. Удаление первого и последнего элементов
        System.out.println("\n4. УДАЛЕНИЕ ПЕРВОГО И ПОСЛЕДНЕГО ЭЛЕМЕНТОВ:");

        Project removedFirst = projectList.removeFirst();
        System.out.println("Удален первый элемент: " + removedFirst.getName());

        Project removedLast = projectList.removeLast();
        System.out.println("Удален последний элемент: " + removedLast.getName());

        System.out.println("\nСписок после удаления:");
        printProjectList(projectList);

        // 5. Получение первого и последнего элементов без удаления
        System.out.println("\n5. ПОЛУЧЕНИЕ ПЕРВОГО И ПОСЛЕДНЕГО ЭЛЕМЕНТОВ БЕЗ УДАЛЕНИЯ:");

        Project firstProject = projectList.getFirst();
        Project lastProject = projectList.getLast();

        System.out.println("Первый элемент (без удаления):");
        firstProject.displayInfo();

        System.out.println("\nПоследний элемент (без удаления):");
        lastProject.displayInfo();

        // 6. Поиск первого элемента, удовлетворяющего условию
        System.out.println("\n6. ПОИСК ПЕРВОГО ЭЛЕМЕНТА ПО УСЛОВИЮ:");
        System.out.println("Условие: проект с бюджетом больше 100000");

        Project foundProject = null;
        for (Project project : projectList) {
            if (project.getBudget() > 100000) {
                foundProject = project;
                break;
            }
        }

        if (foundProject != null) {
            System.out.println("Найден первый проект с бюджетом > 100000:");
            foundProject.displayInfo();
        } else {
            System.out.println("Проекты с бюджетом > 100000 не найдены");
        }

        // Дополнительный поиск: первый IT проект
        System.out.println("\nДополнительный поиск: первый IT проект:");
        for (Project project : projectList) {
            if (project instanceof ITProject) {
                System.out.println("Найден IT проект: " + project.getName());
                ((ITProject) project).conductCodeReview();
                break;
            }
        }

        // 7. Удаление всех элементов, удовлетворяющих условию
        System.out.println("\n7. УДАЛЕНИЕ ВСЕХ ЭЛЕМЕНТОВ, УДОВЛЕТВОРЯЮЩИХ УСЛОВИЮ:");
        System.out.println("Условие: проекты с бюджетом меньше 50000");

        System.out.println("Проекты до удаления: " + projectList.size());

        // Создаем список для хранения удаляемых элементов
        LinkedList<Project> toRemove = new LinkedList<>();

        for (Project project : projectList) {
            if (project.getBudget() < 50000) {
                toRemove.add(project);
            }
        }

        // Удаляем найденные элементы
        projectList.removeAll(toRemove);

        System.out.println("Удалено проектов: " + toRemove.size());
        System.out.println("Проекты после удаления: " + projectList.size());

        if (!toRemove.isEmpty()) {
            System.out.println("Удаленные проекты:");
            for (Project project : toRemove) {
                System.out.println("  - " + project.getName() + " (бюджет: " + project.getBudget() + ")");
            }
        }

        // 8. Проверка, пуст ли список и вывод размера
        System.out.println("\n8. ПРОВЕРКА СПИСКА:");

        boolean isEmpty = projectList.isEmpty();
        int size = projectList.size();

        System.out.println("Список пустой? " + (isEmpty ? "Да" : "Нет"));
        System.out.println("Размер списка: " + size);

        if (!isEmpty) {
            System.out.println("\nФинальный список проектов:");
            printProjectList(projectList);
        }
    }

    // Метод для вывода списка проектов
    private static void printProjectList(LinkedList<Project> list) {
        if (list.isEmpty()) {
            System.out.println("Список пуст");
            return;
        }

        System.out.println("Всего проектов: " + list.size());

        int index = 1;
        for (Project project : list) {
            System.out.println("Проект #" + index + ":");
            System.out.println("  Тип: " + getProjectType(project));
            System.out.println("  Название: " + project.getName());
            System.out.println("  Дедлайн: " + project.getDeadline());
            System.out.println("  Бюджет: $" + project.getBudget());
            System.out.println("  Прогресс: " + project.getProgress() + "%");
            index++;
        }
    }

    // Метод для определения типа проекта
    private static String getProjectType(Project project) {
        if (project instanceof ITProject) {
            return "IT Проект";
        } else if (project instanceof ConstructionProject11) {
            return "Строительный проект";
        } else {
            return "Общий проект";
        }
    }
}