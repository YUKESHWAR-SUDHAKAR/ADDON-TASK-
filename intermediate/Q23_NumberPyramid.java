package basic.to.intermediate;
import java.util.Scanner;
public class Q23_NumberPyramid {
	
	/**This program prints a numeric pyramid pattern where numbers 
	 increase from the middle outwards and then decrease symmetrically. 
	 The pattern is centered and uses nested loops
	 
	 Problem Flow Summary
	Ask user for number of lines (n).
	For each line i from 1 to n:
	Print spaces to align the pyramid.
	Print increasing numbers (i to i + i - 1).
	Print decreasing numbers back to i.
	Move to the next line after printing each row.
	
Input / Output Example
Input:
Enter Number of Lines: 5

Output:
   1
   232
  34543
 4567654
567898765 
	 */
	public static void main(String[] args) {

        // Step 1: Variable Declaration
        /**
         * Declare variable n for number of lines.
         * i, j for loop counters.
         * num to control printed digits.
         */
        int n, i, j, num;

        // Step 2: User Input
        /**
         * Using Scanner class to ask the user for the number of lines.
         */
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of Lines: ");
        n = sc.nextInt();

        // Step 3: Pyramid Pattern Logic
        /**
         * For each line from 1 to n:
         *  - Print n - i spaces for centering.
         *  - Print increasing numbers from i to 2i - 1.
         *  - Print decreasing numbers from 2i - 2 back to i.
         */
        for (i = 1; i <= n; i++) {
            // Print leading spaces
            for (j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // Print increasing numbers
            num = i;
            for (j = 1; j <= i; j++) {
                System.out.print(num);
                num++;
            }

            // Print decreasing numbers
            num = num - 2;
            for (j = 1; j < i; j++) {
                System.out.print(num);
                num--;
            }

            // Move to next line
            System.out.println();
        }

        // Step 4: Close Scanner
        /**
         * Closing the Scanner after use to prevent resource leaks.
         */
        sc.close();
    }

}
