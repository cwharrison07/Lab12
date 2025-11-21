
/**
* File: Lab12Prob01.java
* Class: CSCI 1302
* Author: Chase Harrison and Jonathan Forwood
* Created on: Nov 21, 2025
* Last Modified: Nov 21, 2025
* Description: Lab 12 Problem 03
*/

public class Lab12Prob03 {

	public static void main(String[] args) {
		
		System.out.println(reverseString("abcdefg"));
		
	}
	
	public static String reverseString(String str) {
		return reverseString(str, str.length() - 1);
	}
	
	public static String reverseString(String str, int n) {
		if (n == 0) {
			return str;
		} else {
			return str.substring(n, n + 1) + reverseString(str.substring(0, str.length() - 1));
		}
	}

}
