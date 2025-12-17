package Lab16;
import Lab17.Project;
class RegularEvaluator implements ProjectEvaluator {
    @Override
    public void evaluate(Project project) {
        System.out.println("Обычная оценка проекта: " + project.getName());
    }

    @Override
    public String getEvaluationResult() {
        return "Обычная оценка завершена";
    }
}