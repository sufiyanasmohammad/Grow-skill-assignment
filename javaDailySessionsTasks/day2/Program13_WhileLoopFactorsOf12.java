package day2;

public class Program13_WhileLoopFactorsOf12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int factor = 12;
		int num = 1;
		while(num<=factor) {
			if(factor%num==0)
				System.out.print(num+",");
				num++;
		}
	}

}
