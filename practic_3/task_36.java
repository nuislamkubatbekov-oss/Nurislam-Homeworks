package practic_3;

import java.util.Scanner;

public class task_36 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Вводится натуральное число n>1. Равно ли оно сумме своих делителей (включая единицу, но не включая себя).

        System.out.println("Введите число :");
        int n = scanner.nextInt();
        int sum = 0;

        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                sum += i;
            }
        }
        if (sum == n) {
            System.out.println("TRUE");
        } else {
            System.out.println("FALSE");
        }
    }
}
