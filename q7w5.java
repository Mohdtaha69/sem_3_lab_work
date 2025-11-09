package bca;
import java.util.Scanner;
public class q7w5 {
    public static void main(String[] arg){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the size of array: ");
        int n = s.nextInt();
        int [] a = new int[n];
        for(int i =0; i<n; i++){
            System.out.println("enter the "+ (i+1)+ " element ");
            a[i] = s.nextInt();
        }
        int largest = a[0];
        for(int i =1; i<n; i++){
            if(a[i]>largest){
                largest = a[i];
            }
        }
        System.out.println("the larget element is "+ largest);
    }

}
