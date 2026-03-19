package practic_1;

import java.util.Scanner;

public class Variant7 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите координаты центра круга (х1) и его радиуса (r) : ") ;
        int x1 = scanner.nextInt();
        int r = scanner.nextInt();

        System.out.println("Введите координаты точки (х2) :");
        int x2 = scanner.nextInt();

        int distance = Math.abs(x2 - x1); // берем модул чисел

        if (distance < r ){
            System.out.println("-*** Да, точка лежит внутри круга ***-");
        }else{
            System.out.println("-*** Нет, Точка лежит вне круга ***-");
        }

    }
}
