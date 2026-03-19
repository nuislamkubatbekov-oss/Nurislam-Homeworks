package practic_1;

import java.util.Scanner;

//Дано натуральное число. Является ли оно четвертой степенью некоторого натурального числа?

public class Variant13 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("///*** Введите натуральное чило :");
        int num = scanner.nextInt();

        double num4 = (int) Math.pow(num, 0.25);

        long roundedNum = Math.round(num4);
        long res = roundedNum * roundedNum * roundedNum * roundedNum;

        if(res == num){
            System.out.println("Да, "+num+" является четвертой  степеню "+roundedNum);
        }else {
            System.out.println("Нет, число не является четвертой степеню");
        }

    }
}
