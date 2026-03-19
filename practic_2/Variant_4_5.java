package practic_2;
import java.util.Scanner;

public class Variant_4_5 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите числа А и В : ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        if( a > 2 && b <= 3 ){ // if (a >= 0 || b < -2)
            System.out.println("TRUE");
        }else {
            System.out.println("FALSE");
        }
    }
}
