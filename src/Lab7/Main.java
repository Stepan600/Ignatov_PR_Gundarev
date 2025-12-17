package Lab7;

public class Main {
    public static void main(String[] args) {
        // Создаем объекты
        Messenger messenger = new Messenger();
        SecureMessenger secureMessenger = new SecureMessenger();

        // Демонстрация перегруженных методов в базовом классе
        System.out.println("\nБазовый Messenger");
        messenger.send("Привет мир!");
        messenger.send("Анна", "Как дела?");
        messenger.send("Иван", "Срочное сообщение", "HIGH");
        System.out.println(messenger.toString());

        // Демонстрация переопределенных методов в классе-наследнике
        System.out.println("\nБезопасный SecureMessenger");
        secureMessenger.send("Секретная информация"); // Переопределенный метод
        secureMessenger.send("Мария", "Обычное сообщение"); // Наследованный метод
        secureMessenger.send("Петр", "Важные данные", "URGENT"); // Наследованный метод
        System.out.println(secureMessenger.toString());

        // Показываем разницу в поведении send(String)
        System.out.println("\nСравнение поведения send(String)");
        System.out.print("Messenger: ");
        messenger.send("Тестовое сообщение");

        System.out.print("SecureMessenger: ");
        secureMessenger.send("Тестовое сообщение");
    }
}