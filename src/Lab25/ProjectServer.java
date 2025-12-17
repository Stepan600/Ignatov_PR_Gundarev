package Lab25;

import Lab17.Project;
import Lab17.ProjectStatus;
import Lab18.ProjectContainer;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Date;

public class ProjectServer {
    private static final int PORT = 5555;
    private static ProjectContainer<Project> projectContainer;

    static {
        // Инициализация контейнера с тестовыми проектами
        projectContainer = new ProjectContainer<>("Удаленное управление проектами");
        initializeTestProjects();
    }

    public static void main(String[] args) {
        System.out.println("=== СЕРВЕР УПРАВЛЕНИЯ ПРОЕКТАМИ ===\n");
        System.out.println("Сервер запущен на порту: " + PORT);
        System.out.println("Ожидание подключений клиентов...\n");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                try {
                    // Ожидание подключения клиента
                    Socket clientSocket = serverSocket.accept();
                    System.out.println("Клиент подключен: " +
                            clientSocket.getInetAddress().getHostAddress());

                    // Обработка клиента в отдельном потоке
                    new Thread(() -> handleClient(clientSocket)).start();

                } catch (IOException e) {
                    System.err.println("Ошибка при подключении клиента: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Не удалось запустить сервер: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Обработка клиента
    private static void handleClient(Socket clientSocket) {
        try (
                InputStream in = clientSocket.getInputStream();
                OutputStream out = clientSocket.getOutputStream();
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(in, StandardCharsets.UTF_8));
                PrintWriter writer = new PrintWriter(
                        new OutputStreamWriter(out, StandardCharsets.UTF_8), true)
        ) {
            // Отправляем приветственное сообщение
            writer.println("=== СЕРВЕР УПРАВЛЕНИЯ ПРОЕКТАМИ ===");
            writer.println("Доступные команды:");
            writer.println("LIST - список всех проектов");
            writer.println("GET <id> - информация о проекте");
            writer.println("CREATE <name> <budget> - создать проект");
            writer.println("STATUS <id> <new_status> - изменить статус");
            writer.println("BUDGET - общий бюджет всех проектов");
            writer.println("HELP - показать справку");
            writer.println("EXIT - отключиться");
            writer.println("END"); // Маркер конца приветствия

            String clientMessage;
            while ((clientMessage = reader.readLine()) != null) {
                System.out.println("Получено от клиента: " + clientMessage);

                if ("EXIT".equalsIgnoreCase(clientMessage)) {
                    writer.println("Отключение от сервера. До свидания!");
                    break;
                }

                // Обработка команды
                String response = processCommand(clientMessage);
                writer.println(response);
                writer.println("END"); // Маркер конца ответа
            }

            System.out.println("Клиент отключен: " + clientSocket.getInetAddress());

        } catch (IOException e) {
            System.err.println("Ошибка при работе с клиентом: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                System.err.println("Ошибка при закрытии сокета: " + e.getMessage());
            }
        }
    }

    // Обработка команд от клиента
    private static String processCommand(String command) {
        String[] parts = command.trim().split("\\s+", 3);
        String cmd = parts[0].toUpperCase();

        try {
            switch (cmd) {
                case "LIST":
                    return listProjects();

                case "GET":
                    if (parts.length < 2) {
                        return "Ошибка: укажите ID проекта. Пример: GET 1";
                    }
                    int id = Integer.parseInt(parts[1]);
                    return getProjectInfo(id);

                case "CREATE":
                    if (parts.length < 3) {
                        return "Ошибка: укажите название и бюджет. Пример: CREATE Проект 50000";
                    }
                    String name = parts[1];
                    double budget = Double.parseDouble(parts[2]);
                    return createProject(name, budget);

                case "STATUS":
                    if (parts.length < 3) {
                        return "Ошибка: укажите ID и новый статус. Пример: STATUS 1 ACTIVE";
                    }
                    int projectId = Integer.parseInt(parts[1]);
                    String statusStr = parts[2].toUpperCase();
                    return changeProjectStatus(projectId, statusStr);

                case "BUDGET":
                    return String.format("Общий бюджет всех проектов: %.2f",
                            projectContainer.calculateTotalBudget());

                case "HELP":
                    return getHelp();

                default:
                    return "Неизвестная команда. Введите HELP для списка команд.";
            }
        } catch (NumberFormatException e) {
            return "Ошибка: неверный числовой формат";
        } catch (IllegalArgumentException e) {
            return "Ошибка: " + e.getMessage();
        } catch (Exception e) {
            return "Ошибка сервера: " + e.getMessage();
        }
    }

    // Список всех проектов
    private static String listProjects() {
        if (projectContainer.getSize() == 0) {
            return "Проекты отсутствуют";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("СПИСОК ПРОЕКТОВ:\n");

        for (int i = 0; i < projectContainer.getSize(); i++) {
            Project p = projectContainer.getProject(i);
            sb.append(String.format("%d. %s (Статус: %s, Бюджет: %.2f)%n",
                    p.getId(), p.getName(), p.getStatus().getDisplayName(), p.getBudget()));
        }

        sb.append(String.format("Всего проектов: %d", projectContainer.getSize()));
        return sb.toString();
    }

    // Информация о конкретном проекте
    private static String getProjectInfo(int id) {
        Project project = projectContainer.getProjectById(id);

        if (project == null) {
            return "Проект с ID=" + id + " не найден";
        }

        return String.format(
                "ПРОЕКТ #%d:\n" +
                        "Название: %s\n" +
                        "Статус: %s\n" +
                        "Бюджет: %.2f\n" +
                        "Сроки: %s - %s\n" +
                        "Задач: %d",
                project.getId(),
                project.getName(),
                project.getStatus().getDisplayName(),
                project.getBudget(),
                project.getStartDate(),
                project.getEndDate(),
                project.getTasks().size()
        );
    }

    // Создание нового проекта
    private static String createProject(String name, double budget) {
        if (budget <= 0) {
            return "Ошибка: бюджет должен быть положительным";
        }

        // Создаем даты (текущая + 180 дней)
        Date startDate = new Date();
        Date endDate = new Date(startDate.getTime() + (1000L * 60 * 60 * 24 * 180));

        Project project = new Project(
                name,
                startDate.toString(),
                endDate.toString(),
                budget,
                ProjectStatus.PLANNED
        );

        projectContainer.addProject(project);

        return String.format(
                "Проект создан успешно!\n" +
                        "ID: %d\n" +
                        "Название: %s\n" +
                        "Бюджет: %.2f\n" +
                        "Статус: %s",
                project.getId(), name, budget, ProjectStatus.PLANNED.getDisplayName()
        );
    }

    // Изменение статуса проекта
    private static String changeProjectStatus(int projectId, String statusStr) {
        Project project = projectContainer.getProjectById(projectId);

        if (project == null) {
            return "Проект с ID=" + projectId + " не найден";
        }

        try {
            ProjectStatus newStatus = ProjectStatus.valueOf(statusStr);

            if (project.changeStatus(newStatus)) {
                return String.format("Статус проекта #%d изменен: %s -> %s",
                        projectId, project.getStatus().getDisplayName(), newStatus.getDisplayName());
            } else {
                return String.format("Невозможно изменить статус: %s -> %s",
                        project.getStatus().getDisplayName(), newStatus.getDisplayName());
            }

        } catch (IllegalArgumentException e) {
            return "Неверный статус. Допустимые значения: " +
                    "PLANNED, ACTIVE, ON_HOLD, FINISHED, CANCELLED";
        }
    }

    // Справка по командам
    private static String getHelp() {
        return
                "СПРАВКА ПО КОМАНДАМ:\n" +
                        "LIST - список всех проектов\n" +
                        "GET <id> - подробная информация о проекте\n" +
                        "CREATE <name> <budget> - создать новый проект\n" +
                        "STATUS <id> <new_status> - изменить статус проекта\n" +
                        "BUDGET - общий бюджет всех проектов\n" +
                        "HELP - показать эту справку\n" +
                        "EXIT - отключиться от сервера";
    }

    // Инициализация тестовых проектов
    private static void initializeTestProjects() {
        Date now = new Date();

        Project p1 = new Project(
                "Разработка веб-сайта",
                new Date(now.getTime() - 86400000L * 30).toString(), // 30 дней назад
                new Date(now.getTime() + 86400000L * 60).toString(), // через 60 дней
                50000,
                ProjectStatus.ACTIVE
        );

        Project p2 = new Project(
                "Мобильное приложение",
                new Date(now.getTime() + 86400000L * 7).toString(),  // через 7 дней
                new Date(now.getTime() + 86400000L * 120).toString(), // через 120 дней
                75000,
                ProjectStatus.PLANNED
        );

        Project p3 = new Project(
                "Внедрение CRM",
                new Date(now.getTime() - 86400000L * 90).toString(), // 90 дней назад
                new Date(now.getTime() - 86400000L * 7).toString(),  // 7 дней назад
                100000,
                ProjectStatus.FINISHED
        );

        projectContainer.addProject(p1);
        projectContainer.addProject(p2);
        projectContainer.addProject(p3);

        System.out.println("Инициализировано тестовых проектов: " + projectContainer.getSize());
    }
}
