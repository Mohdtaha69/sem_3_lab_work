package bca;
import java.util.Scanner;
public class q6w6 {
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
        System.out.println(" ");
        System.out.println("enter the element you want to find: ");
        int a = s.nextInt();
        int idx =-1;
        for(int i =0; i<n; i++){
            if(arr[i]==a){
                idx = i;
                break;
            }
        }
        if(idx==-1){
            System.out.println("element not found");
        }
        else{
            System.out.println("element found at "+ idx+"th index");
        }
    }
}