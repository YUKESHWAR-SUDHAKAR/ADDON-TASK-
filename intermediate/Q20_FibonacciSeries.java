package basic.to.intermediate;
import java.util.Scanner;

public class Q20_FibonacciSeries {
	/**
	 * This program calculates and displays the first n numbers in the 
	 Fibonacci sequence. Each number is the sum of the previous 
	 two numbers.
	 
	 Code Flow 
	Input: number of terms n
	Initialize first two terms: f1 = 1, f2 = 1
	Loop from i = 3 to n:
		Find next term using f = f1 + f2
		Shift values for next round
	Display all terms
	
	Sample Input/Output
 	Input:
	How many Fibonacci terms? 10
	Output:
	1 1 2 3 5 8 13 21 34 55

	 */
	public static void main(String[] args) {

        // Step 1: Variable Declaration
        /**
         * We declare variables to store the Fibonacci terms
         * f1 and f2 for the first two terms,
         * f for the next term,
         * and n to take user input for number of terms.
         */
        int f1 = 1, f2 = 1, f, n;

        // Step 2: User Input
        /**
         * Using Scanner class, we ask the user to enter 
         * the number of Fibonacci terms to generate.
         */
        Scanner sc = new Scanner(System.in);
        System.out.print("How many Fibonacci terms? ");
        n = sc.nextInt();

        // Step 3: Displaying the Series
        /**
         * We display the first two terms, and then use a loop to 
         * calculate and print the remaining terms in the series.
         */
        if (n <= 0) {
            System.out.println("Please enter a positive number.");
        } else if (n == 1) {
            System.out.println(f1);
        } else {
            System.out.print(f1 + " " + f2);
            for (int i = 3; i <= n; i++) {
                f = f1 + f2;
                System.out.print(" " + f);
                f1 = f2;
                f2 = f;
            }
        }

        // Step 4: Close Scanner
        /**
         * Always good practice to close the scanner object.
         */
        sc.close();
    }

}
