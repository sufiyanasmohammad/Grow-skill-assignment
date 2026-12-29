package day2;

public class Program12_WhileLoopFactorialOf7 {
	public static void main(String [] args) {
		// TODO Auto-generated method stub
		
		int num =7;
		int fact = 1;
		int count=1;
		while(count<=num) {
			fact = fact*count;
			if(count<num)
				System.out.print(count+"*");
			else
				System.out.print(count);
			count++;
		}
		System.out.println("="+fact);
	}
}