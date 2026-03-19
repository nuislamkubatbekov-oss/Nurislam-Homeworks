package practic_2;
import java.util.Scanner;

public class Variant_12_13 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите число 'a,b,c' :");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        int count = 0;

        if (a > 0) count++;
        if (b > 0) count++;
        if (c > 0) count++;

        if (count == 1){ //  if (count == 2)
            System.out.println("TRUE");
        }else{
            System.out.println("FALSE");
        }
    }
}
