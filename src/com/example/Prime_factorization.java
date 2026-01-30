package com.example;

import java.util.Scanner;
import java.util.*;

public class Prime_factorization{
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		System.out.println("ENter Number: ");
		int n = input.nextInt();
		
		ArrayList<Integer> nums = new ArrayList<>();
		while(n%2 == 0) {
			nums.add(2);
			n = n/2;
		}
		
		for(int i=3; i*i <= n; i=i+2) {
			while(n%i == 0) {
				nums.add(i);
				n = n/i;
			}
		}
		
		if(n>1) {
			nums.add(n);
		}
		
		System.out.println("Prime Factorization of the number is " + nums);
	}
}

//
//🧠 Simple Explanation (Interview-Friendly)
//
//1️⃣ Divide number by 2 until not divisible
//2️⃣ Check only odd numbers (optimization)
//3️⃣ Stop at √n
//4️⃣ Add remaining number if it’s prime
//
//⏱ Time & Space Complexity
//Metric	Value
//Time	O(√n)
//Space	O(log n)

//Good question 👍
//Yes — √n means “square root of n”.
//Let me explain very simply, step-by-step.
//
//🔹 What does √n mean?
//
//√n = square root of n
//
//It is the number which, when multiplied by itself, gives n
//
//Examples
//√4  = 2   (2 × 2 = 4)
//√9  = 3   (3 × 3 = 9)
//√16 = 4   (4 × 4 = 16)
//√25 = 5   (5 × 5 = 25)