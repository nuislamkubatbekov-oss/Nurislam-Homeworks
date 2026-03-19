package practic_1;

import java.util.Scanner;

public class Variant12 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("//****** Введите число : ");
        int num = scanner.nextInt();

        if (num % 5 == 0 && num % 7 == 0){
            System.out.println("Да, число делится на 5 и 7");
        }else {
            System.out.println("Нет, число не делится на 5 и 7 ");
        }





    }
}
