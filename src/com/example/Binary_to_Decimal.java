package com.example;

import java.util.Scanner;

public class Binary_to_Decimal{
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		System.out.println("ENter string: ");
		String str = input.nextLine();
		
		int decimal = 0;
		for(int i=0; i<str.length(); i++) {
			decimal = decimal*2 + (str.charAt(i)-'0');
		}
		
		System.out.println("decimal " + decimal);
	}
}


//🎯 Interview One-Liner (Memorize)
//
//I iterate through the binary string and for each bit multiply the current result by 2 and add the bit value.