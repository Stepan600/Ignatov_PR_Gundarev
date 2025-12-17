package Lab16;
import Lab17.Project;
abstract class ProjectProcessor {
    abstract void process(Project project);

    void logProcessing() {
        System.out.println("Начало обработки проекта...");
    }
}
