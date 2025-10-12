public class Animation {
    public static void main ( String arg []) {
        int num0 = 0;
        int num1 = 1;

        for (int cycle=1; cycle<=5; cycle++) {  // цикл показывающий сколько раз прокрутится анимация

            for (int frame = 1; frame<= 15; frame++) { // для кадров, сколько кадров будет выводится

                for (int line=1; line<=10; line++) { // для строк
                    int shift = 15 - frame; // что бы каждый раз отступ уменьшался

                    for (int indent=1; indent<=shift; indent++) { // насколько будет отступ с лева
                        System.out.print(num0);
                    }

                    for (int column=1; column<= 15; column++) { // для столбцов

                        if (line == column || column == 1 || column ==10) { // выводим статистический рисунок "N"
                            System.out.print(num1);
                        } else {
                            System.out.print(num0);
                        }
                    } System.out.println(); // что бы каждый кадр был по отдельности

                }
                for (int empty=1; empty<20; empty++) { // создаем растояние между кадрами
                    System.out.println();
                }

                try {
                    Thread.sleep(210);  // задержка вывода кадров
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

            }
        }


    }
}
