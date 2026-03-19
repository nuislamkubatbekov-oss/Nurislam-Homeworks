package practic_3;

import java.util.Scanner;

public class task_16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Дано натуральное число N. Найти число, получающееся, если записать цифры числа N в обратном порядке.

        System.out.println("Введите число : ");
        int num = scanner.nextInt();
        int reverse = 0;

        while (num > 0) {
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }
        System.out.println("Число в обратном порядке : " + reverse);
    }
}
