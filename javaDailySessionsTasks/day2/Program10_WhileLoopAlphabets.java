package day2;

public class Program10_WhileLoopAlphabets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		char upperCase = 'A';
		char lowerCase = 'a';
		
		while(upperCase<='E') {
			System.out.println(upperCase+""+lowerCase);
			upperCase++;
			lowerCase++;
		}
	}

}
