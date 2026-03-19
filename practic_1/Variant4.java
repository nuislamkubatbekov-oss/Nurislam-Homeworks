package practic_1;

import java.util.Scanner;

public class Variant4 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите длины ребра кирпича:");

        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        System.out.println("Введите строноны (х,у) отверстия: ");

        int x = scanner.nextInt();
        int y = scanner.nextInt();

        if(a > x || b > y ){
            System.out.println("No");
        }else {
            System.out.println("Yes");
        }

    }

}
