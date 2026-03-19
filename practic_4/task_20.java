package practic_4;

import java.util.Scanner;

public class task_20 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число N:");

        // Читаем число как строку, так удобнее работать с каждой цифрой
        String nStr = scanner.next();
        int uniqueCount = 0;

        // Внешний цикл: перебираем все возможные цифры (от '0' до '9')
        for (char digit = '0'; digit <= '9'; digit++) {

            // Внутренний цикл: проверяем, есть ли текущая цифра в нашей строке
            for (int i = 0; i < nStr.length(); i++) {
                if (nStr.charAt(i) == digit) {
                    uniqueCount++; // Если нашли цифру, увеличиваем счетчик...
                    break;         // ...и сразу выходим из внутреннего цикла, чтобы не считать дубликаты
                }
            }
        }

        System.out.println(uniqueCount);
    }
}