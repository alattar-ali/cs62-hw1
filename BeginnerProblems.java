// Ali Alattar


import java.util.Arrays;

public class BeginnerProblems {


	/**
	 * Q1: FizzBuzz Given an integer n, print the numbers from 1 up to n. However, if the number is divisible by 3, print fizz instead. If the number
	 * is divisible by 5, print buzz instead. If the number is divisible by both 3 and 5, fizzbuzz should be printed.
	 *
	 * @param n - the number to print up to
	 * @return none
	 **/
	public static void fizzBuzz(int n) {
		// TODO: fill in the method!
		for (int i = 1; i <= n; i++) {
			if (i % 3 == 0 && i % 5 == 0) {
				System.out.println("fizzbuzz");
			}
			else if (i % 5 == 0) {
				System.out.println("buzz"); 
			}
			else if (i % 3 == 0) {
				System.out.println("fizz"); 

			}
			else{
				System.out.println(i);
			}
		}

	}

	/**
	 * Q2: String is Palindrome Returns true if input string is a palindrome, else false. The string is case insensitive (e.g., Noon and noon are both
	 * palindromes).
	 *
	 * The .charAt() and .toLowerCase() methods in the Java String class may be helpful. You are not allowed to use other special String methods.
	 *
	 * @param s - the string to check
	 * @return bool - true if s is palindrome, else false
	 **/
	public static boolean isPalindrome(String s) {
		int l = 0;
		int r = s.length() - 1;

		while (l <= r){
			if (s.charAt(l) != s.charAt(r)) {
				return false;

			}
			l += 1;
			r -= 1;
		}

		// TODO: fill in the method!
		return true; 

	}

	/**
	 * Q3: Two Sum Given an array of integers nums and an integer target, return _indices_ of the two numbers such that they add up to target.
	 *
	 * You may assume that each input would have exactly one solution, and you may not use the same element twice.
	 *
	 * You can return the answer in any order.
	 *
	 * @param nums   - an array of integers
	 * @param target - an integer that two elements in nums should add up to
	 * @return an Array containing two indices
	 **/
	public static int[] twoSum(int[] nums, int target) {
		int[] answer = { 0, 0 };
		for (int i = 0; i < nums.length; i++) {
			for (int j = 0; j < nums.length; j++) {
				if (nums[i] + nums[j] == target) {
					int[] indices = {i,j}; 
					return indices;
				}
			}
		}
		// TODO: fill in the method! Feel free to delete/change the variable above.
		return answer;
	}

	/**
	 * Q4: Scores increasing TODO: Write your own comment
	 */
	public static boolean scoresIncreasing(int[] nums) {
		int prev = nums[0]; 
		for (int i = 1; i < nums.length; i++) {
			if (nums[i] < prev) {
				return false;
			}
			prev = nums[i];
		}
		return true; 
			}


	/**
	 * Q5: Matrix multiplication TODO: Write your own comment
	 **/



	public static int[][] matrixMultiply(int[][] a, int[][] b) {
		int[][] product = new int[a.length][b[0].length]; 
		for (int i = 0; i < a.length; i++) {	
    		for (int j = 0; j < b[0].length; j++) {
        		for (int k = 0; k < a[0].length; k++) {
            		product[i][j] += a[i][k] * b[k][j];
        		}
    		}
		}
		return product;
	}

	public static void main(String[] args) {
		System.out.println("Testing fizzbuzz where n = 15:");
		// should print 1, 2, fizz, 4, buzz, fizz, 7, 8, fizz, buzz, 11, fizz, 13, 14,
		// fizzbuzz
		// where the comma is a new line
		fizzBuzz(15);

		System.out.println("Is Panama a palindrome?");
		System.out.println(isPalindrome("Panama")); // false
		System.out.println("Is noon a palindrome?");
		System.out.println(isPalindrome("noon")); // true

		System.out.println("Two sum of {2,7,11,15} and 9:");
		int[] test1 = { 2, 7, 11, 15 };
		// note you need to call Arrays.toString(x) to print Array x
		System.out.println(Arrays.toString(twoSum(test1, 9))); // [0, 1] since 2+7=9

		System.out.println("Scores increasing for {2,7,11,15}:");
		System.out.println(scoresIncreasing(test1)); // should be true
		

		// TODO: Add at least 3 more function calls and tests for each Q in main.

	}
}

