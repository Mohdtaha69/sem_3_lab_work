
import java.util.Scanner;
public class q1w5 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter the size of array");
        int n = s.nextInt();
        int[] arr= new int[n];
        for(int i =0; i<n; i++){
            System.out.println("enter the "+ (i+1)+ " element: ");
            arr[i] = s.nextInt();
        }
        for(int i =0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
