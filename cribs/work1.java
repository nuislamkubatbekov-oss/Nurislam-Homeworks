public class work1 {
    public static void main (String arg []) {
        int raz = 50;
        int a = 0;
        int b = 1;
        int c;
        int i = 1;

        while (i <= 11 ) {
            c = a + b;

            System.out.println( a + " + " + b + " + " + c );

            a = b;
            b = c;

            i++;


        }
    }
}