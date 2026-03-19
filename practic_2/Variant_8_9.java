package practic_2;
import java.util.Scanner;

public class Variant_8_9 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        if (a % 2 != 0 || b % 2 != 0){  // if (a % 2 != 0 || b % 2 != 0)
            System.out.println("TRUE");
        }else{
            System.out.println("FALSE");
        }
    }
}
