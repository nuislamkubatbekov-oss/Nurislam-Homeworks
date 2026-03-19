package practic_1;

import java.util.Scanner;

public class Variant5 {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите двузначное число");
        int num = scanner.nextInt();

        int totalSum = 0;
        int origNum = num;

        while (num > 0){
            totalSum += num % 10;
            num /= 10;

        }
        int squareOfSum = totalSum * totalSum;

        System.out.println("Суума цифр : "+totalSum);
        System.out.println("Квадрат чисел : "+squareOfSum);

        if (squareOfSum > origNum){
            System.out.println("Yes "+squareOfSum +" > "+origNum);
        }else {
            System.out.println("No "+squareOfSum+" < "+origNum);
        }
    }
}
