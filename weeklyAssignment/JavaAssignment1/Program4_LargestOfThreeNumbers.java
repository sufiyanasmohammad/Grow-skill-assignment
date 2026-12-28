package weeklyassignment;

public class Program4_LargestOfThreeNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int number1 = 25;
		int number2 = 48;
		int number3 = 36;
		System.out.println("Enter first number :"+number1);
		System.out.println("Enter second number :"+number2);
		System.out.println("Enter third number :"+number3);
		
		if(number1>=number2 && number1>=number3)
			System.out.println("Largect number :"+number1);
		else if (number2>=number1 && number2>=number3) 
			System.out.println("Largest number :"+number2);
		else
			System.out.println("Largest number :"+number3);
		
	}

}
