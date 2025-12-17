package Lab3;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 1. Задача 8: Проверка диапазона (включительно) - if/else
        System.out.print("Введите x, l, r через пробел: ");
        int x = scanner.nextInt();
        int l = scanner.nextInt();
        int r = scanner.nextInt();
        if (l <= x && x <= r) {
            System.out.println("in");
        } else {
            System.out.println("out");
        }
        // 2. Задача 20: Треугольник по сторонам - switch
        System.out.print("\nВведите стороны треугольника a, b, c через пробел: ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        // Проверка на положительность сторон
        boolean positive = a > 0 && b > 0 && c > 0;
        // Проверка неравенства треугольника
        boolean triangle = (a + b > c) && (a + c > b) && (b + c > a);
        // Используем switch для вывода результата
        switch (positive && triangle ? 1 : 0) {
            case 1:
                System.out.println("yes");
                break;
            default:
                System.out.println("no");
                break;
        }
        // 3. Задача 17: Проверка пароля по длине - тернарный оператор
        scanner.nextLine(); // Очистка буфера
        System.out.print("\nВведите пароль: ");
        String password = scanner.nextLine();

        String result = (password.length() >= 8) ? "ok" : "short";
        System.out.println(result);

        scanner.close();
    }
}

