package basic.to.intermediate;
import java.util.Scanner;
public class Q25_SecondLargestFinder {
	
	/**
	 * This program reads n integers into an array and finds the second
	 largest number among them. It uses a class with methods for input, 
	 processing (finding second largest), and output. It showcases 
	 array handling and object-oriented principles in Java.
	 
	Problem Flow 
	Read input size n
	Store values in array
	Use loop to compare and find:
		largest
		secondLargest
	Display result
	
	Input / Output Example
Input:
Enter how many numbers: 6
Enter the numbers:
10
45
22
45
8
19

Output:
Second largest number is: 22
	 */
	 public static void main(String[] args) {

	        // Step 1: Variable Declaration
	        /**
	         * n - number of elements
	         * i - loop counter
	         * arr - integer array
	         * largest and secondLargest - to track top two values
	         */
	        int n, i;
	        int[] arr;
	        int largest, secondLargest;

	        // Step 2: User Input
	        /**
	         * Using Scanner to take number of inputs and read values into array.
	         */
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter how many numbers: ");
	        n = sc.nextInt();

	        // Create array of size n
	        arr = new int[n];
	        System.out.println("Enter the numbers:");
	        for (i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        // Step 3: Finding Second Largest
	        /**
	         * Initialize largest and secondLargest.
	         * Loop through array and update these values based on comparisons.
	         */
	        if (n < 2) {
	            System.out.println("At least two numbers are required.");
	        } else {
	            largest = secondLargest = Integer.MIN_VALUE;

	            for (i = 0; i < n; i++) {
	                if (arr[i] > largest) {
	                    secondLargest = largest;
	                    largest = arr[i];
	                } else if (arr[i] > secondLargest && arr[i] != largest) {
	                    secondLargest = arr[i];
	                }
	            }

	            if (secondLargest == Integer.MIN_VALUE) {
	                System.out.println("All numbers are the same or second largest doesn't exist.");
	            } else {
	                System.out.println("Second largest number is: " + secondLargest);
	            }
	        }

	        // Step 4: Close Scanner
	        sc.close();
	    }

}
