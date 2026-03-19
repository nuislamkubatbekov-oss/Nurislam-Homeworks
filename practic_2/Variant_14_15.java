package practic_2;
import java.util.Scanner;

public class Variant_14_15 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите число 'a,b,c' :");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        if (a > 0 && b > 0 && c > 0){ //  if (a > 0 || b > 0 || c > 0)
            System.out.println("TRUE");
        }else{
            System.out.println("FALSE");
        }
    }
}
