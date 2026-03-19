package practic_2;
import java.util.Scanner;
/*
34 Даны координаты поля шахматной доски x, y (целые числа, лежащие в диапазоне 1–8).
Учитывая, что левое нижнее поле доски (1, 1) является черным, проверить истинность высказывания:
«Данное поле является белым».

35 Даны координаты двух различных полей шахматной доски x1, y1, x2, y2 (целые числа, лежащие в диапазоне 1–8).
Проверить истинность высказывания: «Данные поля имеют одинаковый цвет».
*/

public class Variant_34_35 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите координаты  поля 'х1,у1' :");
        int x1 = scanner.nextInt();
        int y1 = scanner.nextInt();
      /* System.out.println("Введите координаты  поля 'х2,у2' :");
        int x2 = scanner.nextInt();
        int y2= scanner.nextInt();

       */

        // 34
        if ( (x1 + y1) % 2 != 0  ){
            System.out.println("TRUE");
        }else{
            System.out.println("FALSE");
        }

        /*
        if ( (x1 + y1 ) % 2 == (x2 + y2) % 2 ){
            System.out.println("TRUE");
        }else{
            System.out.println("FALSE");
        } */
    }
}
