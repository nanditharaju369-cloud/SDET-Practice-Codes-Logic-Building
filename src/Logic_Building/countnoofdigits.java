package Logic_Building;

public class countnoofdigits {

	public static void main(String[] args) {
		int num=65789876;
		int digit=0;
		int count=0;
		
		
		while(num!=0) {
			num=num/10;//
			count++;
		}
		System.out.println(count);
	}

}
