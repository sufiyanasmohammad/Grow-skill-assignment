package weeklyassignment;

public class Program5_UpperCaseOrLowerCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		char alpha='G';
		char alpha1 = 'm';
		char alpha2 = '!';
		System.out.println("Enter a character :"+alpha);
		if(alpha>=65 && alpha<=91)
			System.out.println(alpha+" is a uppercase letter");
		else if (alpha1>=92 && alpha1<=117) 
			System.out.println(alpha1+" is a lowercase letter");
		else
			System.out.println(alpha2+" is not a letter, please enter the correct letter");
		
	}

}
