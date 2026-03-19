package practic_1;

import java.util.Scanner;

public class Variant9 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("//***** Введите число: ");
        int a = scanner.nextInt();

        double cubeRoot = Math.cbrt(a); // берем кубический корень
        long rounRoot = Math.round(cubeRoot); // округляем число

        if (rounRoot * rounRoot * rounRoot == a){
            System.out.println("Yes");
        }else {
            System.out.println("No");
        }

    }
}
