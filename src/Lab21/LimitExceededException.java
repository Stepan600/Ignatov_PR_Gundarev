package Lab21;

// Исключение для превышения лимита
public class LimitExceededException extends ProjectException {
    private double limit;
    private double actual;

    public LimitExceededException(String message, double limit, double actual) {
        super(message);
        this.limit = limit;
        this.actual = actual;
    }

    public double getLimit() {
        return limit;
    }

    public double getActual() {
        return actual;
    }

    @Override
    public String getMessage() {
        return super.getMessage() + String.format(" (лимит: %.2f, фактически: %.2f)", limit, actual);
    }
}
