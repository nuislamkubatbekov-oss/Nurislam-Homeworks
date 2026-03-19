package practic_1;

import java.util.Scanner;

public class Variant11 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("//****** Введите данные первой прямой : ");
        double k1 = scanner.nextDouble();
        double b1 = scanner.nextDouble();

        System.out.println("//****** Введите данные второй прямой : ");
        double k2 = scanner.nextDouble();
        double b2 = scanner.nextDouble();

        if (k1 == k2 && b1 == b2 ){
            System.out.println("Пярмые совпадают ");
        }else if (k1 == k2){
            System.out.println("Пярмые паралельны ");
        }else {
            double x;
            double y;
            x = (b2 - b1) / (k1 - k2);
            y = k1 * x + b1;

            System.out.println("Точка пересечения прямых = ("+ x + ";" + y + ")" );
        }





    }
}
