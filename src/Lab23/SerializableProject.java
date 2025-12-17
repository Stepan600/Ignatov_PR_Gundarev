package Lab23;

import Lab17.ProjectStatus;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// Класс проекта с поддержкой сериализации
public class SerializableProject implements Serializable {

    // Версия класса для контроля сериализации
    public static final long serialVersionUID = 1L;

    // Поля разных типов для демонстрации
    private int id;
    private String name;
    private double budget;
    private Date startDate;
    private Date endDate;
    private ProjectStatus status;
    private transient String temporaryData; // Поле не будет сериализовано
    private List<String> teamMembers;

    // Конструкторы
    public SerializableProject() {
        this.teamMembers = new ArrayList<>();
        this.temporaryData = "Временные данные";
    }

    public SerializableProject(int id, String name, double budget,
                               Date startDate, Date endDate, ProjectStatus status) {
        this();
        this.id = id;
        this.name = name;
        this.budget = budget;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    // Метод для добавления участника команды
    public void addTeamMember(String member) {
        teamMembers.add(member);
    }

    // Метод для расчета длительности проекта в днях
    public long getDurationInDays() {
        if (startDate != null && endDate != null) {
            long diff = endDate.getTime() - startDate.getTime();
            return diff / (1000 * 60 * 60 * 24);
        }
        return 0;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }

    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }

    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }

    public ProjectStatus getStatus() { return status; }
    public void setStatus(ProjectStatus status) { this.status = status; }

    public List<String> getTeamMembers() { return teamMembers; }

    public String getTemporaryData() { return temporaryData; }
    public void setTemporaryData(String temporaryData) { this.temporaryData = temporaryData; }

    @Override
    public String toString() {
        return String.format(
                "SerializableProject[id=%d, name='%s', budget=%.2f, startDate=%s, endDate=%s, " +
                        "status=%s, teamMembers=%d, temporaryData='%s', duration=%d дней]",
                id, name, budget, startDate, endDate, status.getDisplayName(),
                teamMembers.size(), temporaryData, getDurationInDays()
        );
    }
}