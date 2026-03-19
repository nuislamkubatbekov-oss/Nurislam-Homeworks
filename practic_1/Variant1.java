package practic_1;

import java.util.Scanner;
import java.util.stream.StreamSupport;

public class Variant1 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("ВВедите три числа : ");

        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();


        int max = a;
        if (b > max){ max = b; }
        if (c > max){ max = c; }

//        int max = Math.max(a,Math.max(b,c));

//        int[] numbers = {a,b,c};
//        java.util.Arrays.sort(numbers);
//        int max = numbers[numbers.length-1];

//        int max = (a>b) ? (a > c ? a : c ) : (b > c ? b : c );

        // int age = 10;
        // String status = (age >= 18) ? "Ок" : "Рано";
        System.out.println("Самое большое число :" + max);
    }
}
