package day3;

public class Program_Break {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Hello");
		int num = 1;
		while(num<=10) {
			
			if(num == 5)
			break;
			System.out.print(num+" ");
			num++;
		}
		System.out.println("\nBye");
	}

}
