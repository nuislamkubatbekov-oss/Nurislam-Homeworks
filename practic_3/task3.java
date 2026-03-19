package practic_3;

import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Дано натуральное число N. Найти количество цифр в десятичной записи числа N, равных 1.

        System.out.println("Введите число : ");
        int num = scanner.nextInt();
        int count = 0;

        while (num > 0) {
            if (num % 10 == 1) {
                count++;
            }
            num = num / 10;
        }
        System.out.println("Количество цифр равных 1 в числе : " + count);

    }
}
