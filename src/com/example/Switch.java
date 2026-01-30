package com.example;
import java.util.*;
public class Switch {

	public static void main(String[] args) {
		
		int a = 20;
		int b = 10;
		int ans = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter operator: ");
		String operator = sc.next();

		
		switch(operator) {
		
		case "+":
			 ans = a+b;
			System.out.println("ans is: "+ ans);
			break;
			
			
		case "-":
			 ans = a-b;
			System.out.println("ans is: "+ ans);
			break; 
			
		case "*":
			 ans = a*b;
			System.out.println("ans is: "+ ans);
			break;
			
		case "/":
			 ans = a/b;
			System.out.println("ans is: "+ ans);
			break;
			
		default:
			System.out.println("try again");
			break;
		}

	}

}
