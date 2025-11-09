package bca;
import java.util.Scanner;

public class assignment3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = s.nextInt();

        int[] arr = new int[n];

        // Input loop
        for(int i = 0; i < arr.length; i++) {
            System.out.print("Enter element " + (i+1) + ": ");
            arr[i] = s.nextInt();
        }

        // initialize min and max
        int max = arr[0];
        int min = arr[0];

        // loop to find min and max
        for(int i = 1; i < arr.length; i++) {
            // check for max
            if(arr[i]> max) {
                max = arr[i];
            }

            // check for min
            if(arr[i]<min) {
                min = arr[i];
            }
        }

        System.out.println("Largest element = " + max);
        System.out.println("Smallest element = " + min);
    }
}
