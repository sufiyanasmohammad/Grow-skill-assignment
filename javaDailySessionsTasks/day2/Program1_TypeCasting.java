package day2;

public class Program1_TypeCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Implicit typecasting or Upcasting
		int num=10;
		float marks = num;
		System.out.println(marks);
		
		long phoneNumber = num;
		System.out.println(phoneNumber);
		
		//Explicit or Downcasting
		float salary = 100.50F;
		int data = (int) salary;
		System.out.println(data);
		
		//Boolean result = true;
		//int level = (int) result;
		
		long bankNumber = 1234467891234L;
		int data2 = (int)bankNumber;
		System.out.println(data2);
		
		int value = 75;
		char alpha = (char)value;
		System.out.println(alpha);
		
	}

}
