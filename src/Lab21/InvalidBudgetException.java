package Lab21;

public class InvalidBudgetException extends ProjectException {
    private double invalidBudget;

    public InvalidBudgetException(String message, double invalidBudget) {
        super(message);
        this.invalidBudget = invalidBudget;
    }

    public InvalidBudgetException(String message, String projectName, double invalidBudget) {
        super(message, projectName);
        this.invalidBudget = invalidBudget;
    }

    public double getInvalidBudget() {
        return invalidBudget;
    }

    @Override
    public String getMessage() {
        return super.getMessage() + " (некорректный бюджет: " + invalidBudget + ")";
    }
}
