package practic_1;

import java.util.Scanner;

public class Variant2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите три числа, для проверки возможен ли триугольник с такими углами :");

        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        if(a+b>c && a+c>b && b+c>a){
            System.out.println("True");
        }else {
            System.out.println("False");
        }
    }
}
