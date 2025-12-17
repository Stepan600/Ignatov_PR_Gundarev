package Lab17;

public enum ProjectStatus {
    PLANNED(1, "Запланирован", "Проект находится на этапе планирования"),
    ACTIVE(2, "Активный", "Проект находится в активной разработке"),
    ON_HOLD(3, "Приостановлен", "Проект временно приостановлен"),
    FINISHED(4, "Завершен", "Проект успешно завершен"),
    CANCELLED(5, "Отменен", "Проект отменен");

    private final int id;
    private final String displayName;
    private final String description;

    // Конструктор
    ProjectStatus(int id, String displayName, String description) {
        this.id = id;
        this.displayName = displayName;
        this.description = description;
    }

    // Геттеры
    public int getId() {
        return id;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    // Метод с логикой - проверка допустимости перехода между статусами
    public boolean canTransitionTo(ProjectStatus newStatus) {
        // Матрица допустимых переходов
        switch (this) {
            case PLANNED:
                return newStatus == ACTIVE || newStatus == CANCELLED;
            case ACTIVE:
                return newStatus == ON_HOLD || newStatus == FINISHED || newStatus == CANCELLED;
            case ON_HOLD:
                return newStatus == ACTIVE || newStatus == CANCELLED;
            case FINISHED:
            case CANCELLED:
                return false; // Завершенные и отмененные проекты нельзя изменить
            default:
                return false;
        }
    }

    // Метод для получения статуса по ID
    public static ProjectStatus getById(int id) {
        for (ProjectStatus status : values()) {
            if (status.getId() == id) {
                return status;
            }
        }
        throw new IllegalArgumentException("Неверный ID статуса: " + id);
    }

    // Метод для проверки, является ли проект активным
    public boolean isActive() {
        return this == ACTIVE || this == ON_HOLD;
    }

    @Override
    public String toString() {
        return displayName + " (" + description + ")";
    }
}
