package Lab21;

public class InvalidDateException extends ProjectException {
    private String invalidDate;

    public InvalidDateException(String message, String invalidDate) {
        super(message);
        this.invalidDate = invalidDate;
    }

    public InvalidDateException(String message, String projectName, String invalidDate) {
        super(message, projectName);
        this.invalidDate = invalidDate;
    }

    public String getInvalidDate() {
        return invalidDate;
    }
}
