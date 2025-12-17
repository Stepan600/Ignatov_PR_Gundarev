package Lab21;

import Lab17.Project;
import Lab17.ProjectStatus;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ProjectValidator {

    private static final double MIN_BUDGET = 1000;
    private static final double MAX_BUDGET = 1000000;
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void validateBudget(double budget, String projectName)
            throws InvalidBudgetException {

        if (budget < MIN_BUDGET) {
            throw new InvalidBudgetException(
                    "Бюджет слишком мал. Минимальный бюджет: " + MIN_BUDGET,
                    projectName, budget);
        }

        if (budget > MAX_BUDGET) {
            throw new InvalidBudgetException(
                    "Бюджет превышает максимально допустимый. Максимум: " + MAX_BUDGET,
                    projectName, budget);
        }
    }

    public static void validateDates(String startDate, String endDate, String projectName)
            throws InvalidDateException {

        try {
            LocalDate start = LocalDate.parse(startDate, DATE_FORMATTER);
            LocalDate end = LocalDate.parse(endDate, DATE_FORMATTER);

            if (start.isAfter(end)) {
                throw new InvalidDateException(
                        "Дата начала не может быть позже даты окончания",
                        projectName, startDate + " > " + endDate);
            }

            if (start.isBefore(LocalDate.now())) {
                throw new InvalidDateException(
                        "Дата начала не может быть в прошлом",
                        projectName, startDate);
            }

            if (start.plusYears(2).isBefore(end)) {
                throw new InvalidDateException(
                        "Проект не может длиться более 2 лет",
                        projectName, startDate + " - " + endDate);
            }

        } catch (DateTimeParseException e) {
            throw new InvalidDateException(
                    "Некорректный формат даты. Используйте формат: ГГГГ-ММ-ДД",
                    projectName, startDate + "/" + endDate);
        }
    }

    public static void validateProjectName(String name) throws ProjectException {
        if (name == null || name.trim().isEmpty()) {
            throw new ProjectException("Название проекта не может быть пустым");
        }

        if (name.length() < 3) {
            throw new ProjectException("Название проекта должно содержать минимум 3 символа");
        }

        if (name.length() > 100) {
            throw new ProjectException("Название проекта слишком длинное (максимум 100 символов)");
        }
    }

    public static void validateStatusChange(ProjectStatus current, ProjectStatus newStatus,
                                            String projectName) throws InvalidStatusChangeException {

        if (!current.canTransitionTo(newStatus)) {
            throw new InvalidStatusChangeException(
                    "Недопустимое изменение статуса проекта",
                    projectName, current.getDisplayName(), newStatus.getDisplayName());
        }
    }

    public static void validateProject(Project project) throws ProjectException {
        validateProjectName(project.getName());
        validateBudget(project.getBudget(), project.getName());
        validateDates(project.getStartDate(), project.getEndDate(), project.getName());
    }
}