package practic_3;

import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        //Дано натуральное число N. Найти количество цифр в десятичной записи числа N.

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите число : ");
        int num = scanner.nextInt();
        int count = 0;

        while (num > 0) {
            num = num / 10;
            count++;
        }
        System.out.println("Количество цифр в числе : " + count);

    }
}
