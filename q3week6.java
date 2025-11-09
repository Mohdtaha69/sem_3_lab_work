package bca;
import java.util.Scanner;
public class q3week6 {
    public static void main(String[] args) {
        Scanner s  = new Scanner(System.in);
        System.out.println("enter the number of element : ");
        int n = s.nextInt();
        int [] arr = new int[n];
        for(int i =0; i<n; i++){
            System.out.println("enter the "+(i+1) +" element: ");
            arr[i] = s.nextInt();
        }
        for(int i =0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
        int t = arr[0];
        arr[0] = arr[n-1];
        arr[n-1] = t;
        System.out.println("");
        System.out.println("after changing first and last element");

        for(int i =0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
