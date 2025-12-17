package Lab7;

class Messenger {
    // Перегруженные методы send()
    public void send(String message) {
        System.out.println("Отправка: " + message);
    }

    public void send(String recipient, String message) {
        System.out.println("Отправка для " + recipient + ": " + message);
    }

    public void send(String recipient, String message, String priority) {
        System.out.println("Отправка для " + recipient + " [" + priority + "]: " + message);
    }

    // toString для базового класса
    @Override
    public String toString() {
        return "Базовый Messenger";
    }
}
