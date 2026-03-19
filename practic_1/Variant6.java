package practic_1;

import java.util.Scanner;

public class Variant6 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("Введите координаты Ферзья :");

            int x1 = scanner.nextInt();
            int y1 = scanner.nextInt();

            System.out.println("Введите координаты Пешки :");

            int x2 = scanner.nextInt();
            int y2 = scanner.nextInt();

            boolean onBoard = (x1>=1 && x1<=8) && (y1>=1 && y1<=8) &&
                              (x2>=1 && x2<=8) && (y2>=1 && y2<=8);

            if (!onBoard){
                System.out.println("//**** ОШИБКА!!! ****//"+ "\n /** Введите координаты только от 1 до 8 **/ ");
                continue;
            }

            int dx2 = (x1 - x2) * (x1 - x2);
            int dy2 = (y1 - y2) * (y1 - y2);

            if ( x1 == x2 || y1 == y2  || dx2 == dy2 ){
                System.out.println("//****** ФЕРЗЬ БЬЁТ ПЕШКУ ******//");
            }else{
                System.out.println("//****** ФЕРЗЬ ПРОМАЗАЛ ******//");
            }
             break;
        }

    }
}
