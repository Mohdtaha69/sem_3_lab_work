package bca;
import java.util.Scanner;
public class q6w7 {
    public static void fibo(int ft,int st,int n){
        if(n==0){
            return;
        }
        int ct = ft + st;
        System.out.print(ct+" ");
        fibo(st,ct,n-1);

    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter the number of terms ");
        int n = s.nextInt();
        if(n==0){
            System.out.println("enter a valid no");
        }
        else if(n==1){
            System.out.println("0");
        }
        else if(n==2){
            System.out.println("0 1 ");
        }
        else{
            fibo(0,1,n-2);
        }
        
       
    }
}
