public class verxx {
    public static void main(String[] args) {
        int size = 10; // размер квадрата

        for (int i = size; i >= 1; i--) {          // начинаем с 10 и уменьшаем
            // сначала печатаем пробелы (слева)
            for (int j = 1; j <= size - i; j++) {
                System.out.print(" ");
            }
            // потом печатаем звёздочки
            for (int k = 1; k <= i; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
