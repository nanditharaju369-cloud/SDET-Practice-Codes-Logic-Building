package Logic_Building;

public class swapusingbitwise {

	public static void main(String[] args) {
		int a=10;
		int b=20;
		
		//a=10--divide 10 by 2 untill qutiont becomes 0 and write its binary digit from bottom to top
		//exOR--when 2 bits are same it gives 0 when diff it gives 1
		
		
		a=a^b;
		b=a^b;
		a=a^b;
		
		System.out.println(a);
		System.out.println(b);

	}

}
