package practic_3;

import java.util.Scanner;

public class task9 {
    public static void main(String[] args) {
        //Дано целое число N. Вычислить
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число N : ");
        int n = scanner.nextInt();
        double result = 0;

        for (int i = 1; i <= n; i++) {
            result = Math.sqrt(2 + result);
        }
        System.out.print("N = ");
        System.out.printf("%.2f",result);
    }
}
