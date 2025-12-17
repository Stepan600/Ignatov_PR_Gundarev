package Lab5;

public class Main {

    // 1. Метод toFahrenheit(int c) – из Цельсия в Фаренгейты
    public static double toFahrenheit(int celsius) {
        return celsius * 9.0 / 5 + 32;
    }

    // 2. Метод toCelsius(int f) – из Фаренгейтов в Цельсии
    public static double toCelsius(int fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9;
    }

    // 3. Метод isComfortTemp(int t) – комфортная ли температура (20–25°C)
    public static boolean isComfortTemp(int temperature) {
        return temperature >= 20 && temperature <= 25;
    }

    public static void main(String[] args) {

        System.out.println("\n1. Преобразование Цельсий Фаренгейт:");
        int[] celsiusTests = {0, 20, 100, -10};
        for (int c : celsiusTests) {
            System.out.printf("%d°C = %.1f°F\n", c, toFahrenheit(c));
        }

        System.out.println("\n2. Преобразование Фаренгейт Цельсий:");
        int[] fahrenheitTests = {32, 68, 100, -4};
        for (int f : fahrenheitTests) {
            System.out.printf("%d°F = %.1f°C\n", f, toCelsius(f));
        }

        System.out.println("\n3. Проверка комфортной температуры (20-25°C):");
        int[] tempTests = {15, 20, 22, 25, 30};
        for (int t : tempTests) {
            System.out.printf("%d°C - комфортная? %b\n", t, isComfortTemp(t));
        }
    }
}
