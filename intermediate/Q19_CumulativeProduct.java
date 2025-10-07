package basic.to.intermediate;
import java.util.Scanner;

public class Q19_CumulativeProduct {
	
	/**
	 * This program reads a set of numbers from the user and calculates 
	 the cumulative product, which means multiplying all the numbers 
	 together one by one.
	 
	 Code Flow 
	Get number count n
	Use for loop to input numbers
	Multiply each number with product
	Print final result
	
	Test Data
	Input:
	6.2, 12.3, 5.0, 18.8, 7.1, 12.8
	Output:
	Cumulative Total = 514537.165312


	 */
	 public static void main(String[] args) {

	        // Step 1: Variable Declaration
	        /**
	         * Declare variables for count, input numbers, and product.
	         */
	        int n;
	        double num, product = 1.0;

	        // Step 2: User Input - Get how many numbers
	        /**
	         * Ask user how many numbers they will enter.
	         */
	        Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter how many numbers you want to multiply: ");
	        n = scanner.nextInt();

	        // Step 3: Loop to Read Numbers and Multiply
	        /**
	         * Read each number and multiply to the product.
	         */
	        for (int i = 1; i <= n; i++) {
	            System.out.print("Enter number " + i + ": ");
	            num = scanner.nextDouble();
	            product *= num;
	        }

	        // Step 4: Display Result
	        /**
	         * Print the final cumulative product result.
	         */
	        System.out.printf("Cumulative Total = %.6f\n", product);

	        // Step 5: Close Scanner
	        scanner.close();
	    }
}
