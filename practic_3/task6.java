package practic_3;

import java.util.Scanner;

public class task6 {
    public static void main(String[] args) {
        //Даны целые числа X и Y. Вычислить X^Y.

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите число 'X' :");
        int x = scanner.nextInt();
        System.out.println("Введите число 'Y' :");
        int y = scanner.nextInt();
        int result = 1;

        for (int i = 0; i < y; i++) {
            result *= x;
        }
        System.out.println("X^Y = " + result);
    }
}
