package dailyassignment;

public class CalculatorUsingSwitchCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int result = 0;
		int firstNumber = 20;
		System.out.println("Enter  first number :"+firstNumber);
		
		int secondNumber = 6;
		System.out.println("Enter  second number :"+secondNumber);
		
		char operator = '%';
		System.out.println("Enter operator "+operator);
		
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
