package practic_3;

import java.util.Scanner;

public class task5 {
    public static void main(String[] args) {
        //Дано натуральное число N. Вычислить N!!,
        // определяемое как произведение четных чисел от 2 до N,
        // если N четно, либо как произведение нечетных чисел от 1 до N, если N нечетно.

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите число : ");
        int num = scanner.nextInt();
        int result = 1;

        if (num % 2 == 0) {
            for (int i = 2; i <= num; i += 2) {
                result *= i;
            }
        } else {
            for (int i = 1; i <= num; i += 2) {
                result *= i;
            }
        }
        System.out.println("N!! = " + result);
    }
}