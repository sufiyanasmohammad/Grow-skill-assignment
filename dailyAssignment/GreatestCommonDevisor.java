package dailyassignment;

public class GreatestCommonDevisor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num1 = 24;
		System.out.println("Enter first number :"+num1);
		
		int num2 = 36;
		System.out.println("Enter second number :"+num2);
		
		int gcd = 1;
		int count=1;
		
		while(count<=num1) {
			if(num1%count==0 && num2%count==0)
				gcd=count;
			count++;
		}
		System.out.println(gcd);
	}

}
