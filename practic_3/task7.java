package practic_3;

import java.util.Scanner;

public class task7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите число X");
        int x = scanner.nextInt();
        System.out.println("Введите число y");
        int y = scanner.nextInt();
        int resY = 1;
        int resX = 1;

        for (int i = 0; i < y; i++) {
            resY *= 2;
        }
        for(int j = 0; j < resY; j++){
            resX *= x;
        }
        System.out.println("X^Y^2 = "+resX);

    }
}
