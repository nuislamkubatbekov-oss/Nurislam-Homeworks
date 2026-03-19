package practic_1;

import java.util.Scanner;

public class Variant3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите числа корней дискриманта");

        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();

        double d = b * b - 4 * a * c;
        
        if (d<0){
            System.out.println("No");
        } else if (d==0) {
            double x = -b / (2*a);
            System.out.println("x = "+x);
        }else {
            double t;
            double squareRoot = d / 2;

          for (int i = 0; i <10; i++){
            t = squareRoot;
            squareRoot = (t + (d/t)) /2;
          }
            double x1 = (-b + squareRoot) / (2 * a);
            double x2 = (-b - squareRoot) / (2 * a);
            System.out.println("x1 = "+x1+"\n"+"x2 = "+x2);
        }




    }
}
