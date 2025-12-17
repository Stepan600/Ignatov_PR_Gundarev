package Lab4;

import java.util.Random;
import java.util.Scanner;
public class Main {

    // Метод для печати массива
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // 1. Сформировать массив случайных чисел от 10 до 99
        System.out.print("Введите размер массива (N): ");
        int n = scanner.nextInt();

        int[] array = new int[n];
        System.out.println("Сгенерированный массив:");
        for (int i = 0; i < n; i++) {
            array[i] = random.nextInt(90) + 10; // 10..99
        }
        printArray(array);

        // 2. Определить количество двузначных чисел, у которых сумма цифр чётная
        int countEvenDigitSum = 0;
        System.out.println("\nДвузначные числа с чётной суммой цифр:");
        for (int num : array) {
            if (num >= 10 && num <= 99) {
                int digit1 = num / 10;
                int digit2 = num % 10;
                int sum = digit1 + digit2;
                if (sum % 2 == 0) {
                    countEvenDigitSum++;
                    System.out.print(num + " ");
                }
            }
        }
        System.out.println("\nКоличество таких чисел: " + countEvenDigitSum);

        // 3. Вывести массив и результат
        System.out.println("\nИтоговый массив:");
        printArray(array);
        System.out.println("Количество двузначных чисел с чётной суммой цифр: " + countEvenDigitSum);

        scanner.close();
    }
}
