package basic.to.intermediate;
import java.util.Scanner;
public class Q24_ArrayAverage {
	
	/**
	 * This program reads n numbers into an array, calculates the average 
	 of those numbers using a loop, and displays the result. 
	 It demonstrates how to use arrays and object-oriented concepts 
	 like classes and methods in Java.
	 
	Problem Flow
	Read input size n
	Read n elements into array
	Loop through array to compute sum
	Divide sum by n to get average
	Display result
	
	 Input / Output Example
Input:
Enter how many numbers: 5
Enter the numbers:
10
20
30
40
50

Output:
Average of the numbers: 30.00


	 */
	public static void main(String[] args) {

        // Step 1: Variable Declaration
        /**
         * Declare variables:
         * n - number of elements
         * sum - total of all elements
         * avg - calculated average
         * i - loop counter
         * arr - integer array to store n numbers
         */
        int n, i;
        float sum = 0, avg;
        int[] arr;

        // Step 2: User Input
        /**
         * Using Scanner class to read array size and values.
         */
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many numbers: ");
        n = sc.nextInt();

        // Create array of size n
        arr = new int[n];

        // Read n elements into the array
        System.out.println("Enter the numbers:");
        for (i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Step 3: Calculate Sum
        /**
         * Loop through the array and add all elements to sum.
         */
        for (i = 0; i < n; i++) {
            sum += arr[i];
        }

        // Step 4: Calculate Average
        avg = sum / n;

        // Step 5: Display Result
        System.out.printf("Average of the numbers: %.2f\n", avg);

        // Step 6: Close Scanner
        sc.close();
    }

}
