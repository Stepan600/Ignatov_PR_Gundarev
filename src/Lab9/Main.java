package Lab9;
import java.util.ArrayList;
public class Main {
    static void main() {
        // 1. Создаем список персонажей
        ArrayList<Character> characters = new ArrayList<>();

        // Добавляем 5 персонажей
        characters.add(new Character("Воин", 100));
        characters.add(new Character("Маг", 45));
        characters.add(new Character("Лучник", 25));
        characters.add(new Character("Лекарь", 60));
        characters.add(new Character("Вор", 15));

        System.out.println(characters.get(2));

        // 2. Выводим всех через for
        System.out.println("Все персонажи (через for)");
        for (int i = 0; i < characters.size(); i++) {
            System.out.println(characters.get(i));
        }

        // Выводим всех через for-each (проще)
        System.out.println("\nВсе персонажи (через for-each)");
        for (Character ch : characters) {
            System.out.println(ch);
        }

        // 3. Добавляем в начало и конец
        characters.add(0, new Character("Новый в начале", 80));
        characters.add(new Character("Новый в конце", 90));

        System.out.println("\nПосле добавления");
        for (Character ch : characters) {
            System.out.println(ch);
        }

        // 4. Удаляем элементы
        characters.remove(1); // удаляем по индексу 1 (второй элемент)

        System.out.println("\nПосле удаления по индексу");
        for (Character ch : characters) {
            System.out.println(ch);
        }

        // 5. Размер списка
        System.out.println("\nСейчас в списке: " + characters.size() + " персонажей");

        // 6. Получаем элемент по индексу
        Character firstChar = characters.get(0);
        System.out.println("Первый персонаж: " + firstChar.getName());

        // 7. Меняем HP у персонажа
        System.out.println("\nБыло: " + characters.get(2));
        characters.get(2).setCurrentHp(10); // ставим мало HP
        System.out.println("Стало: " + characters.get(2));

        // 8. Ищем первого с HP < 30 (ЗАДАНИЕ ВАРИАНТА 7)
        System.out.println("\nИщем первого с HP < 30");
        boolean found = false;

        for (Character ch : characters) {
            if (ch.getCurrentHp() < 30) {
                System.out.println("Найден: " + ch.getName() + " (HP: " + ch.getCurrentHp() + ")");
                found = true;
                break; // останавливаем поиск после первого
            }
        }

        if (!found) {
            System.out.println("Нет персонажей с HP < 30");
        }

        // 9. Проверяем, есть ли конкретный персонаж
        Character testChar = new Character("Маг", 45);
        // contains тут не сработает правильно (нужен equals), поэтому просто проверяем имена
        System.out.println("\nПроверяем, есть ли Маг в списке");
        boolean hasMage = false;
        for (Character ch : characters) {
            if (ch.getName().equals("Маг")) {
                hasMage = true;
                break;
            }
        }
        System.out.println("Есть ли Маг в списке? " + (hasMage ? "Да" : "Нет"));
        // 10. Очищаем список
        characters.clear();
        System.out.println("\nСписок очищен. Размер: " + characters.size());

        // Проверяем, что список пуст
        if (characters.isEmpty()) {
            System.out.println("Список пустой!");
        }
    }
}
