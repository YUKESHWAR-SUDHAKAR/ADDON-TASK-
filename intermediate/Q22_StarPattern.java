package basic.to.intermediate;
import java.util.Scanner;
public class Q22_StarPattern {
	
	/**This program prints a right-aligned triangle star pattern using 
	 nested for loops. The number of lines (n) is provided by the user.
	 
	Problem Flow
	Get number of lines from user.
	Loop from 1 to n (line-by-line).
	For each line:
	Print n - i spaces.
	Print i stars.
	Go to the next line.

	Input / Output Example
	Input:
	How many Lines? 5
	Output:
   *
   **
  ***
 ****
*****

	 */
	public static void main(String[] args) {

        // Step 1: Variable Declaration
        /**
         * Declare variable n to store number of lines.
         * i and j are loop counters.
         */
        int n, i, j;

        // Step 2: User Input
        /**
         * Using Scanner class to take the number of lines from user.
         */
        Scanner sc = new Scanner(System.in);
        System.out.print("How many Lines? ");
        n = sc.nextInt();

        // Step 3: Star Pattern Logic
        /**
         * Outer loop runs from 1 to n for each line.
         * Inner loop 1 prints spaces: from 1 to n - i.
         * Inner loop 2 prints stars: from 1 to i.
         */
        for (i = 1; i <= n; i++) {
            // Print spaces
            for (j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Print stars
            for (j = 1; j <= i; j++) {
                System.out.print("*");
            }
            // Move to next line
            System.out.println();
        }

        // Step 4: Close Scanner
        /**
         * Closing the scanner after use.
         */
        sc.close();
    }

}
