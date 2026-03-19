package practic_2;
import java.util.Scanner;

public class Variant1 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите число 'a' :");
        int a = scanner.nextInt();

        if (a > 0 ){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }
}
