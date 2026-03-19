package practic_3;

import java.util.Scanner;

public class task_26 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Вводятся начальный член a0 и шаг арифметической прогрессии d. Вводится также натуральное число n.
        //Определить, принадлежит ли введенное число n арифметической прогрессии с начальным членом a0 и шагом d.

        System.out.println("Введите начальный член арифметической прогрессии :");
        int a0 = scanner.nextInt();
        System.out.println("Введите шаг арифметической прогрессии :");
        int d = scanner.nextInt();
        System.out.println("Введите число n :");
        int n = scanner.nextInt();

        int an = a0 + (n - 1) * d; // Вычисляем an

        if (an == n) { // Проверяем, принадлежит ли n арифметической прогрессии
            System.out.println("Число принадлежит арифметической прогрессии");
        } else { // Если n не принадлежит арифметической прогрессии
            System.out.println("Число не принадлежит арифметической прогрессии");
        }
    }
}
