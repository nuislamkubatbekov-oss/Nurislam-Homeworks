package practic_3;

import java.util.Scanner;

public class task8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Дано целое число N. Вычислить N!.

        System.out.println("Введите число N : ");
        int n = scanner.nextInt();
        int result = 1;

        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        System.out.println("N! = " + result);
    }
}
