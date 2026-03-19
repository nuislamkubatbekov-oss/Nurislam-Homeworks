package cribs;
import java.util.Scanner;

public class WorkWithFor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите цифру :");
        int num = scanner.nextInt();
        int sum = 0;


        for (int temp = num;temp > 0; temp /= 10) {
            sum += temp % 10;
        }
        System.out.println("Сумма : "+sum);
    }
}