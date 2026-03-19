package practic_2;
import java.util.Scanner;

/*
36 Даны координаты двух различных полей шахматной доски x1, y1, x2, y2 (целые числа, лежащие в диапазоне 1–8).
Проверить истинность высказывания: «Ладья за один ход может перейти с одного поля на другое».

37 Даны координаты двух различных полей шахматной доски x1, y1, x2, y2 (целые числа, лежащие в диапазоне 1–8).
Проверить истинность высказывания: «Король за один ход может перейти с одного поля на другое».
*/

public class Variant_36_37 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите координаты 'x1,y1' (1-8) :");
        int x1 = scanner.nextInt();
        int y1 = scanner.nextInt();
        System.out.println("Введите координаты 'x2,y2' (1-8) :");
        int x2 = scanner.nextInt();
        int y2 = scanner.nextInt();

        // 36 Ладья
        boolean rook = ( x1 == x2 || y1 == y2 );

        // 37 Король
        boolean king = (Math.abs(x1 - x2) <= 1 && Math.abs(y1 - y2) <= 1);

        // 38 Слон
        boolean slon = (Math.abs(x1 - x2)  == Math.abs(y1 - y2) );

        // 39 Ферзь
        boolean queen = slon || rook;

        // 40 Конь
        boolean knight = (Math.abs(x1 - x2) * Math.abs(y1 - y2) == 2);



        System.out.println("Ладья может: " + rook);
        System.out.println("Король может: " + king);
        System.out.println("Слон может: " + slon);
        System.out.println("Ферзь может: " + queen);
        System.out.println("Конь может: " + knight);

    }
}
