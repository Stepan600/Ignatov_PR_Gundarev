package Lab7;

class SecureMessenger extends Messenger {
    // Переопределяем send(String) - добавляем префикс [ENCRYPTED]
    @Override
    public void send(String message) {
        System.out.println("[ENCRYPTED] Отправка: " + message);
    }

    // Переопределяем toString
    @Override
    public String toString() {
        return "Безопасный SecureMessenger с шифрованием";
    }
}