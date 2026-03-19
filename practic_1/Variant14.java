package practic_1;

import java.util.Scanner;

//Даны два целых числа. Верно ли, что они заканчиваются на одну и ту же цифру?

public class Variant14 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("///*** Введите первое чило :");
        int num1 = scanner.nextInt();

        System.out.println("///*** Введите второе чило :");
        int num2 = scanner.nextInt();

        int digit1 = num1 % 10;
        int digit2 = num2 % 10;

        if (digit1 == digit2){
            System.out.println("Да, последние цифры совпадают : "+digit1+ " = "+digit2);
        }else {
            System.out.println("Нет, последние цифры не совпадают : "+digit1 + " != " +digit2);
        }
    }
}
