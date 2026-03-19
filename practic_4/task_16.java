package practic_4;

import java.util.Scanner;

public class task_16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число N:");
        long n = scanner.nextLong(); // Используем long для больших чисел

        boolean found = false;
        long x = 1;

        // Перебираем x, пока произведение x * (x+1) * (x+2) не достигнет или не превысит N
        while (x * (x + 1) * (x + 2) <= n) {
            if (x * (x + 1) * (x + 2) == n) {
                found = true;
                System.out.println("Да! " + x + " * " + (x+1) + " * " + (x+2) + " = " + n);
                break;
            }
            x++;
        }

        if (!found) {
            System.out.println("Нет, нельзя представить " + n + " в таком виде.");
        }
    }
}