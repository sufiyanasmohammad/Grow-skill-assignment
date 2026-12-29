package day2;

public class Program12_WhileLoopFactorialOf7 {
	public static void main(String [] args) {
		// TODO Auto-generated method stub
		
		int num =7;
		int fact = 1;
		
		while(num>0) {
			fact = fact*num;
			num--;
		}
		System.out.println(fact);
	}
}