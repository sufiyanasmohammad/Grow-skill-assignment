package dailyassignment;

import java.util.Scanner;

public class CalculatorUsingSwitchCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int firstNumber = 20;
		int secondNumber = 6;
		int result = 0;
		
		System.out.println("Enter  first number :"+firstNumber);
		
		
		System.out.println("Enter  second number :"+secondNumber);
		
		
		char operator = '%';
		System.out.println("Enter operator :"+operator);
		
		switch(operator) {
		case '+' : 
			
				result = firstNumber+secondNumber;
				System.out.println("Result :"+result);
			break;
			
		case '-' :  
				result = firstNumber-secondNumber;
				System.out.println("Result :"+result);
			break;
			
		case '*' : 
				result = firstNumber*secondNumber;
				System.out.println("Result :"+result);
			break;
		
		case '/' :
				if(secondNumber!=0)
					result=firstNumber/secondNumber;
				else
					System.out.println("cannot devide by zero");
				System.out.println("Result :"+result);
			break;
			
		case '%' :
			if(secondNumber!=0)
				result = firstNumber%secondNumber;
			else
				System.out.println("cannot devide by zero");
			System.out.println("Result :"+result);
			break;
		
		default :
			System.out.println("Invalid operator");

		}
	}

}
