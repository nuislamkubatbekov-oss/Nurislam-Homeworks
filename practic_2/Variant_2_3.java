package practic_2;
import java.util.Scanner;
//Дано целое число A. Проверить истинность высказывания: «Число A является четным/нечетным».
public class Variant_2_3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();

        if (a % 2 ==  0 ){
            System.out.println("NO"); // Yes
        }else{
            System.out.println("YES"); // NO
        }
    }
}
