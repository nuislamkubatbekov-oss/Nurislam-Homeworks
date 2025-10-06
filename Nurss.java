public class Nurss 
{
    public static void main(String[] args) {
        int san = 2;       
        int stepen = 3; 
        int dop = 1;   

        if (stepen <= 10) {

            for (int i = 1; i <= stepen; i = i+1) 
            {
                dop = dop * san; 
                if (i == stepen) 
                {
                    System.out.println("2 в степени " + stepen + " = " + dop);
                }
            }

        }
            else {
            System.out.println("Ошибка");
        }
    }
}