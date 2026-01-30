package com.example;

public class Conditionalstmt {

	public static void main(String[] args) {
		
		// simple if
		
//		int a = 20;
//		int b = 30;
//		if(a<b) {
//			System.out.println("welcome");
//		}
		
		// if -else 
		
//		int a = 40;
//		int b = 30;
//		if(a<b) {
//			System.out.println("welcome");
//		}else {
//			System.out.println("else is executed here");
//		}
		
		String mobile = "oppo";
		if(mobile.equals("vivo")){
			System.out.println("puchase");
		}
		else if(mobile.equals("samsung")) {
			System.out.println("purchase");
		}
		else if(mobile.equals("oppo")) {
			System.out.println("Purchase");	
		}
		else {
			System.out.println("Exit From Amazon");
		}


	}

}
