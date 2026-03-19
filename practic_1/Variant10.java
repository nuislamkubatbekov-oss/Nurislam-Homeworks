package practic_1;

import static java.lang.Math.abs;

public class Variant10 {
    public static void main(String[] args){

        double[] vec1 = {10,0,-10,0};
        double[] vec2 = {0,10,0,-10};

        double ax = vec1[2] - vec1[0];
        double ay = vec1[1] - vec1[3];

        double bx = vec2[2] - vec2[0];
        double by = vec2[1] - vec2[3];

        double res = (ax * bx) + (ay * by);

        if (abs(res) < 1e-9){
            System.out.println("Yes");
        }else {
            System.out.println("No");
        }




    }
}
