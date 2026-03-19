package practic_2;
import java.util.Scanner;

public class Variant_6_7 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();


        if (a > b && b > c && a < c ){ // if ( a > b && b < c )
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }
}
