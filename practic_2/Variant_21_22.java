package practic_2;
import java.util.Scanner;
//Дано трехзначное число. Проверить истинность высказывания:
// «Цифры данного числа образуют возрастающую последовательность». 21

//Дано трехзначное число. Проверить истинность высказывания:
// «Цифры данного числа образуют возрастающую или убывающую последовательность». 22

public class Variant_21_22 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите число 'a' :");
        int a = scanner.nextInt();

        int d1 = a / 100;
        int d2 = (a / 10) % 10;
        int d3 = a % 10;

        boolean isIncreasing = (d1 < d2 && d2 < d3);
       // boolean isDecreasing = (d1 > d2 && d2 > d3);

        if (isIncreasing){ // (isIncreasing || isDecreasing)
            System.out.println("TRUE");
        }else{
            System.out.println("FALSE");
        }
    }
}
