import java.util.Scanner;

public class Homework_2 {
    public static void main(String arg[]){
        Scanner scanner = new Scanner(System.in);

        String [] arr = new String[13];
        int result = 0;

        for (int i = 0; i < 13; i++) {
            System.out.println("Введите элемент №" + (i + 1) + ": ");
            arr[i] = scanner.nextLine();
        }

        for (int i = 0; i < 13; i++) {
            String current = arr[i];

            if (current.length() == 0) {
                System.out.println("Ошибка:  №" + (i + 1) + " содержит пустой элемент" );
                return;
            }


            for (int j = 0; j < current.length(); j++) {
                char el = current.charAt(j);
                if (el < '0' || el > '9') {
                    System.out.println("Ошибка: элемент №" + (i + 1) + " содержит недопустимые символы");
                    return;
                }
            }


            result += Integer.parseInt(current);
        }
        System.out.println("Сумма = " + result);


    }
}





