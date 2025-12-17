package Lab21;

public class InvalidStatusChangeException extends ProjectException {
    private String fromStatus;
    private String toStatus;

    public InvalidStatusChangeException(String message, String fromStatus, String toStatus) {
        super(message);
        this.fromStatus = fromStatus;
        this.toStatus = toStatus;
    }

    public InvalidStatusChangeException(String message, String projectName,
                                        String fromStatus, String toStatus) {
        super(message, projectName);
        this.fromStatus = fromStatus;
        this.toStatus = toStatus;
    }

    public String getFromStatus() {
        return fromStatus;
    }

    public String getToStatus() {
        return toStatus;
    }

    @Override
    public String getMessage() {
        return super.getMessage() + " (" + fromStatus + " -> " + toStatus + ")";
    }
}
