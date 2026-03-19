package practic_4;

import java.util.Scanner;

public class task_6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Дано число N. Найти количество чисел в интервале от 1 до N, являющихся "перевертышами" –
        //при выписывании их цифр в обратном порядке получается то же самое число.
        System.out.println("Введите число 'N' :");

        int n = scanner.nextInt();
        int count = 0;
        for (int i = 1; i <= n; i++) {
            int temp = i;
            int reverse = 0;
            while (temp > 0) {
                int digit = temp % 10;
                reverse = reverse * 10 + digit;
                temp /= 10;
            }
            if (reverse == i) {
                count++;
            }
        }
        System.out.println("Количество перевертышев : " + count);
    }
}
