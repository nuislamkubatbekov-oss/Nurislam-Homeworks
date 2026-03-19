package practic_2;
import java.util.Scanner;

public class Variant_18_19 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите число 'a,b,c' :");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        int count = 0;

        if (a == b) count++;
        if (b == c) count++;
        if (c == a) count++;

        // if ( a + b == 0 || b + c == 0 || c + a ==0 )
        if (count >= 1 ){
            System.out.println("TRUE");
        }else{
            System.out.println("FALSE");
        }
    }
}
