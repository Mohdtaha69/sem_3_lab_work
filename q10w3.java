package bca;
import java.util.Scanner;

public class q10w3 {
    public static void main(String[] arg){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the radius");
        float rad = s.nextFloat();
        float circumcenter  = 3.14f * rad * 2;
        System.out.println("area is "+ circumcenter);
    }
}
