package practic_3;
import java.util.Scanner;

public class task1 {
    public static void main(String[] args) {
        //Дано натуральное число N. Найти сумму цифр числа N.
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите число : ");
        int num = scanner.nextInt();
        int sum = 0;
        for (int temp = num; temp > 0; temp /= 10) {
            sum += temp % 10;
        }
        System.out.println("Сумма : " + sum);
    }
}
