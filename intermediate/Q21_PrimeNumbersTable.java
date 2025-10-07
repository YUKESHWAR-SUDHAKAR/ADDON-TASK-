package basic.to.intermediate;
import java.util.Scanner;

public class Q21_PrimeNumbersTable {
	
	/**
	 * This program reads a number n and prints the first n prime numbers.
	 A prime number is a number that is divisible only by 1 and itself.
	 
	 Problem Flow
	Get input n (how many primes).
	Start checking from 2.
	Use isPrime() to validate.
	If prime, print it and increment count.
	Stop when count reaches n.
	 
	Input / Output Example
	Input:
	How many Prime numbers? 10
	Output:
	2 3 5 7 11 13 17 19 23 29

	 */
	public static void main(String[] args) {

        // Step 1: Variable Declaration
        /**
         * Declare variables:
         * n - number of primes to print
         * count - to count how many primes are printed
         * num - current number being checked for primality
         */
        int n, count = 0, num = 2;

        // Step 2: User Input
        /**
         * Using Scanner class to get input from user
         * for how many prime numbers to print.
         */
        Scanner sc = new Scanner(System.in);
        System.out.print("How many Prime numbers? ");
        n = sc.nextInt();

        // Step 3: Prime Number Generation
        /**
         * Using a while loop to find the first n prime numbers.
         * For each number, check if it's prime using isPrime().
         * If yes, print it and increment count.
         */
        while (count < n) {
            if (isPrime(num)) {
                System.out.print(num + " ");
                count++;
            }
            num++;
        }

        // Step 4: Close Scanner
        /**
         * Closing the scanner to avoid resource leaks.
         */
        sc.close();
    }

    // Step 5: Prime Check Method
    /**
     * A method to check if a number is prime.
     * Returns true if num is prime, false otherwise.
     */
    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }


}
