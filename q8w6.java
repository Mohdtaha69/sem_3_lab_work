package bca;
import java.util.Scanner;
public class q8w6 {
    public static void main(String[] arg){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the size: ");
        int n = s.nextInt();
        int [] arr = new int[n];
        for(int i =0; i<n; i++){
            System.out.println("enter the "+ (i+1)+" element");
            arr[i] = s.nextInt();
        }
        // logic
        for(int i =0; i<n; i++){
            for (int j=0; j<n-1-i; j++){
                if(arr[j]>arr[j+1]){
                    int t = arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1] = t;
                }
            }
        }
        int second_largest = arr[n-2];
        System.out.println(second_largest);
    }

}
// find the o(n) method
