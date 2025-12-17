package Lab25;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

class ProjectTestClient {
    public static void main(String[] args) {
        System.out.println("=== ТЕСТОВЫЙ КЛИЕНТ ДЛЯ АВТОМАТИЧЕСКОГО ТЕСТИРОВАНИЯ ===\n");

        String[] testCommands = {
                "LIST",
                "GET 1",
                "GET 99",
                "CREATE Тестовый_проект 25000",
                "STATUS 1 ACTIVE",
                "STATUS 1 FINISHED",
                "STATUS 99 ACTIVE",
                "BUDGET",
                "LIST",
                "HELP",
                "EXIT"
        };

        try (Socket socket = new Socket("localhost", 5555);
             BufferedReader reader = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter writer = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)) {

            System.out.println("Подключено к серверу");

            // Пропускаем приветственное сообщение
            String line;
            while (!(line = reader.readLine()).equals("END")) {
                // Просто читаем, не выводим
            }

            // Выполняем тестовые команды
            for (String command : testCommands) {
                System.out.println("\n>>> Отправка команды: " + command);
                writer.println(command);

                if ("EXIT".equals(command)) {
                    break;
                }

                System.out.println("Ответ сервера:");
                while (!(line = reader.readLine()).equals("END")) {
                    System.out.println(line);
                }

                // Пауза между командами
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }

            System.out.println("\nТестирование завершено.");

        } catch (IOException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }
}
