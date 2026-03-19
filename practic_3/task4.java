package practic_3;

import java.util.Scanner;

public class task4 {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Введите целое число : ");

    int n = scanner.nextInt();
    boolean isPrime = true;


    for (int i = 2; i*i <= n; i++) {
        if (n % i == 0) {
            isPrime = false;
            break;
        }
    }

    if (isPrime) {
        System.out.println("Число является простым");
    } else {
        System.out.println("Число не является простым");
    }
    }
}

