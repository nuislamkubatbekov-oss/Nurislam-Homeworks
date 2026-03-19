package practic_2;
import java.util.Scanner;

public class Variant_16_17 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите число 'a' :");
        int a = scanner.nextInt();

        // if (a % 2 != 0 && a/10 >= 10 && a/10 <= 99)
        if (a % 2 == 0 && a/10 >= 1 && a/10 <= 9){
            System.out.println("TRUE");
        }else{
            System.out.println("FALSE");
        }
    }
}
