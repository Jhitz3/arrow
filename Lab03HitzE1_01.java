package com.vogella.eclipse.ide.first;
/*
 * 
( X ) You name your program LB0## LastnameE#_##, where you change the LastName to your own last name and ## for the labnumber.
( X ) You program compiles without errors and warnings.
( X ) Your program tells the user what the program does.
( X ) Your program runs as indicated in the exercise, make sure you identify and address all the objectives in the exercise
( X ) Your code is easy to read and made appropriate use of spaces, indentation, and blank lines. ALSO PROPER GRAMMMAR NO TYPOS AND GOOD SENTENCE CASE
( X ) You followed the naming conventions and used a class name that starts with a capital letter, variable names that are full and descriptive and start with a lower case letter, and constant names that are in all capital letters.
( X ) Your code is well documented and has javadoc style comments before the class and main method.
           Comments need to be full and descriptive outlining the purpose of key elements in your code
( X ) Your code is efficiently written.
( X ) You are able to understand and explain any of the line items in your code.
 
 
 
Link Video: https://www.screencast.com/t/QyKpsaUrj87X
 
*/

import java.util.Scanner;

public class Lab03HitzE1_01 {
	public static void main(String[] args) {
	
		try (Scanner scnr = new Scanner(System.in)) {
		int arrowBaseHeight = 0;
		int arrowBaseWidth = 0;
		int arrowHeadWidth = 0;
		
		//explains the program to the user
		System.out.println("This program will create a half arrow. You will input a base height, width, and head width for the arrow."); 
		System.out.println("Be sure that the head width is a larger number than the base width.");
		System.out.println();
		
		//ask the user for the dimensions of the arrow
		System.out.println("Enter arrow base height: ");
		arrowBaseHeight = scnr.nextInt();
		
		System.out.println("Enter arrow base width: ");
		arrowBaseWidth = scnr.nextInt();
		
		System.out.println("Enter arrow head width: ");
		arrowHeadWidth = scnr.nextInt();
		
		//create the arrow
		while (arrowHeadWidth <= arrowBaseWidth) {
			System.out.println("Enter arrow head width: ");
			arrowHeadWidth = scnr.nextInt();
		}
		
		System.out.println();
		
		//create the width of the arrows base
		String ast = "";
		for (int x = 1; x <= arrowBaseWidth; x++) {
			ast+= "*";
		}
	
		//create the height of the arrows base
		for (int i = 1; i <= arrowBaseHeight; i++) {
			System.out.println(ast);
		}
		
		//create the arrow head
		int tempHeadWidth = arrowHeadWidth;
		for (int y = 1; y <= arrowHeadWidth; y++) {
			for (int z = tempHeadWidth; z > 0; z--) {
				System.out.print("*");
			}
			tempHeadWidth -= 1;
			System.out.println();
		}
			
		}
	}
}
