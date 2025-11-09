package bca;
import java.util.Scanner;
public class q7w7 {
    public static int GCD(int a,int b){
        if(b==0){
            return a;
        }
        return GCD(b,(a%b));
    }
    public static void main(String[] args) {
        System.out.println("enter the two number: ");
        Scanner s = new Scanner(System.in);
        int a = s.nextInt();
        int b = s.nextInt();

        int hcf = GCD(a,b);
        System.out.println("the hcf is "+ hcf);
    }
}
