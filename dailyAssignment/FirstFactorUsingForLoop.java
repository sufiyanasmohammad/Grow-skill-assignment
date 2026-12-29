package dailyassignment;

public class FirstFactorUsingForLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num=36;
		for(int i=1; i<=num; i++) {
			if(num%1==0 && i>5) {
				System.out.println(i);
				break;
			}
		}
	}

}
