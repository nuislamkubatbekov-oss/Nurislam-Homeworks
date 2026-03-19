package practic_1;

import java.util.Scanner;
import java.util.Arrays;

public class Variant8 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("//***** Введите 3 числа: ");

        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        int[] numbers = {a,b,c};
        Arrays.sort(numbers);

        System.out.println(numbers[0]+ " " +numbers[1]+ " "+ numbers[2]);

    }
}
