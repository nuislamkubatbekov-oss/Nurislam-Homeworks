package practic_1;

import java.util.Scanner;

public class Variant06 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        Service service = new Service();

        System.out.println("//---****** ВЫБЕРИТЕ ФИГУРУ ДЛЯ АТАКИ ******---// : \n");
        System.out.println("""
                -***- Король  [1]
                -***- Ферзь   [2]
                -***- Ладья   [3]
                -***- Конь    [4]
                -***- Тур     [5]""");

        int choseNum = scanner.nextInt();
        String choseResult = service.getNameOfFigure(choseNum);
        System.out.println(choseResult);
    }
}

class Service{
    String figureName;
    String getNameOfFigure(int Num){
        return switch (Num) {
            case 1 -> "Вы выбрали -*- КОРОЛЯ -*-";
            case 2 -> "Вы выбрали -*- ФЕРЗЬЯ -*-";
            case 3 -> "Вы выбрали -*- ЛАДЬЮ -*-";
            case 4 -> "Вы выбрали -*- КОНЯ -*-";
            case 5 -> "Вы выбрали -*- ТУРА -*-";
            default -> "-** НЕПРАВИЛЬНО **- \nВыберите кнопки 1-5";
        };
    }
}
