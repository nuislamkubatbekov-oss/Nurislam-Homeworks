public class verxx {
    public static void main(String arg[] ) {
        int size = 10; 

        for (int i = size; i >= 1; i--) {          
            for (int j = 1; j <= size - i; j++) {
                System.out.print(" ");
            }
            
            for (int k = 1; k <= i; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
