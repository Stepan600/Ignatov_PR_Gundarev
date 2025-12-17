package Lab21;

public class ProjectException extends Exception {
    private String projectName;

    public ProjectException(String message) {
        super(message);
    }

    public ProjectException(String message, String projectName) {
        super(message);
        this.projectName = projectName;
    }

    public ProjectException(String message, Throwable cause) {
        super(message, cause);
    }

    public String getProjectName() {
        return projectName;
    }

    @Override
    public String getMessage() {
        if (projectName != null) {
            return "Проект '" + projectName + "': " + super.getMessage();
        }
        return super.getMessage();
    }
}