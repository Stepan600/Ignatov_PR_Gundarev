package Lab1;

public class Main {
    public static void main(String[] args) {
        // Задание 1: Сумма вклада со сложными процентами за 2 года
        double deposit = 50000;
        double interestRate = 8.0;
        int years = 2;

        double finalAmount = deposit * Math.pow(1 + interestRate / 100, years);
        System.out.printf("1. Сумма вклада через %d года: %.2f руб.\n", years, finalAmount);

        // Задание 2: Любимое число
        int favoriteNumber = 7;
        System.out.println("2. Любимое число: " + favoriteNumber);

        // Задание 3: Инкремент и декремент
        int count = 5;
        System.out.println("3. Демонстрация инкремента и декремента:");
        System.out.println("   Начальное значение count = " + count);
        System.out.println("   Постфиксный инкремент (count++): " + (count++));
        System.out.println("   После инкремента count = " + count);
        System.out.println("   Префиксный декремент (--count): " + (--count));
        System.out.println("   После декремента count = " + count);
    }
}

