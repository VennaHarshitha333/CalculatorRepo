package com.abcdemo;

import java.util.Scanner;

public class Calcy2 {
	class Solution {

	   
	    public static double calculate(double a, char op, double b) {

	        switch (op) {
	            
	            case '-': return a - b;
	            case '*': return a * b;
	            case '/':
	                if (b == 0) return Double.NaN;  // or handle error
	                return a / b;
	            default:
	                return Double.NaN; // invalid operator
	        }
	    }

	    
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter the numbers:");

	        double a = sc.nextDouble();
	        char op = sc.next().charAt(0);
	        double b = sc.nextDouble();

	        System.out.println(calculate(a, op, b));
	        System.out.println(calculate(a, op, b));
	    }
	    

	
		// TODO Auto-generated method stub

	}

}
