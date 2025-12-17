package Lab21;

public class ProjectNotFoundException extends ProjectException {
    private int projectId;

    public ProjectNotFoundException(String message, int projectId) {
        super(message);
        this.projectId = projectId;
    }

    public int getProjectId() {
        return projectId;
    }

    @Override
    public String getMessage() {
        return super.getMessage() + " (ID проекта: " + projectId + ")";
    }
}
