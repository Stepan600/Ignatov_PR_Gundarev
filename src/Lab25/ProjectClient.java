package Lab25;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ProjectClient {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 5555;

    public static void main(String[] args) {
        System.out.println("=== КЛИЕНТ УПРАВЛЕНИЯ ПРОЕКТАМИ ===\n");
        System.out.println("Подключение к серверу " + SERVER_HOST + ":" + SERVER_PORT);

        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
             Scanner scanner = new Scanner(System.in)) {

            // Настройка потоков ввода/вывода
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            PrintWriter writer = new PrintWriter(
                    new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);

            System.out.println("Успешно подключено к серверу!\n");

            // Чтение приветственного сообщения от сервера
            String serverMessage;
            while (!(serverMessage = reader.readLine()).equals("END")) {
                System.out.println(serverMessage);
            }

            // Основной цикл взаимодействия
            boolean running = true;
            while (running) {
                System.out.print("\nВведите команду (HELP для справки): ");
                String userInput = scanner.nextLine();

                // Отправка команды серверу
                writer.println(userInput);

                if ("EXIT".equalsIgnoreCase(userInput)) {
                    System.out.println("Отключение от сервера...");
                    running = false;
                    continue;
                }

                // Чтение ответа от сервера
                System.out.println("\nОтвет сервера:");
                while (!(serverMessage = reader.readLine()).equals("END")) {
                    System.out.println(serverMessage);
                }
            }

            System.out.println("Клиент завершил работу.");

        } catch (IOException e) {
            System.err.println("Ошибка подключения к серверу: " + e.getMessage());
            System.out.println("Убедитесь, что сервер запущен на " + SERVER_HOST + ":" + SERVER_PORT);
        }
    }
}

