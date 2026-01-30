package com.example;
import java.util.*;

public class mini_project_calculator {

    public static void main(String[] args) {

        int a = 20;
        int b = 25;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter operator (+, -, *, /): ");
        String operator = sc.next();

        if (operator.equals("+")) {
            System.out.println("Ans is: " + (a + b));
        } 
        else if (operator.equals("-")) {
            System.out.println("Ans is: " + (a - b));
        } 
        else if (operator.equals("*")) {
            System.out.println("Ans is: " + (a * b));
        } 
        else if (operator.equals("/")) {
            System.out.println("Ans is: " + (a / b));
        } 
        else {
            System.out.println("Invalid operator");
        }

        sc.close();
    }
}
