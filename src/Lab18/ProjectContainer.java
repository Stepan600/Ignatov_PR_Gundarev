package Lab18;

import java.util.ArrayList;
import java.util.List;
import Lab17.Project;
import Lab17.ProjectStatus;
// Обобщенный класс-контейнер для проектов
// T должен быть подклассом Project или самим Project
public class ProjectContainer<T extends Project> {
    private List<T> projects;
    private String containerName;

    // Конструкторы
    public ProjectContainer(String containerName) {
        this.containerName = containerName;
        this.projects = new ArrayList<>();
    }

    public ProjectContainer(String containerName, T initialProject) {
        this(containerName);
        addProject(initialProject);
    }

    // Метод для добавления проекта
    public void addProject(T project) {
        projects.add(project);
        System.out.println("Проект '" + project.getName() + "' добавлен в контейнер '" + containerName + "'");
    }

    // Метод для получения проекта по индексу
    public T getProject(int index) {
        if (index >= 0 && index < projects.size()) {
            return projects.get(index);
        } else {
            throw new IndexOutOfBoundsException("Неверный индекс: " + index);
        }
    }

    // Метод для получения проекта по ID
    public T getProjectById(int id) {
        for (T project : projects) {
            if (project.getId() == id) {
                return project;
            }
        }
        return null;
    }

    // Обобщенный метод для вывода информации о проектах определенного статуса
    public <S extends ProjectStatus> List<T> getProjectsByStatus(S status) {
        List<T> result = new ArrayList<>();
        for (T project : projects) {
            if (project.getStatus() == status) {
                result.add(project);
            }
        }
        return result;
    }

    // Метод для расчета общего бюджета всех проектов
    public double calculateTotalBudget() {
        double total = 0;
        for (T project : projects) {
            total += project.getBudget();
        }
        return total;
    }

    // Метод для вывода всех проектов
    public void displayAllProjects() {
        System.out.println("\n=== Контейнер: " + containerName + " ===");
        System.out.println("Всего проектов: " + projects.size());
        System.out.println("Общий бюджет: " + calculateTotalBudget());

        for (int i = 0; i < projects.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, projects.get(i));
        }
    }

    // Метод для подсчета проектов по статусу
    public int countProjectsByStatus(ProjectStatus status) {
        int count = 0;
        for (T project : projects) {
            if (project.getStatus() == status) {
                count++;
            }
        }
        return count;
    }

    // Геттеры
    public List<T> getProjects() { return projects; }
    public String getContainerName() { return containerName; }
    public int getSize() { return projects.size(); }

    @Override
    public String toString() {
        return String.format("Контейнер '%s' содержит %d проектов", containerName, projects.size());
    }
}
