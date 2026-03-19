package practic_1;//Даны координаты концов двух отрезков. Пересекаются ли они
//(пересекающимися будем называть фигуры, имеющие хотя бы одну общую точку).
//        (x1, y1), (x2, y2) - first point
//        (x3, y3), (x4, y4) - second point

public class Variant15 {
    public static void main(String[] args){

        int[] p1 = {-2,1}; // x1 y1
        int[] p2 = {3,0};// x2 y2
        int[] p3 = {5,-3}; // x3 y3
        int[] p4 = {1,1}; // x4 y4

        int v1 = getOperation(p1,p2,p3);
        int v2 = getOperation(p1,p2,p4);
        int v3 = getOperation(p3,p4,p1);
        int v4 = getOperation(p3,p4,p2);
        
        if (v1*v2<0){
            System.out.println("Yes");
        } else if (v1 == 0 || v2 == 0 || v3 == 0 || v4 == 0 ) {
            System.out.println("Отрезки касаются или лежат на одной прямой");
        }else {
            System.out.println("No");
        }

    }
    static int getOperation(int[] a, int[] b, int[] c){
        return (int)(b[0] - a[0]) * (c[1] - a[1]) - (int)(b[1] - a[1]) * (c[0] - a[0]);
    }

}
