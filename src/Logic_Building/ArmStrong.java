package Logic_Building;

public class ArmStrong {

	public static void main(String[] args) {
		int num=1533;
		int lastdigit;
		int copy=num;
		int armstrong=0;
		
		while(copy!=0) {
			lastdigit=copy%10;
			copy=copy/10;
			armstrong=armstrong+(lastdigit*lastdigit*lastdigit);
			
		}
		if(armstrong==num) {
		System.out.println("It is ARmstrong");
	}
		else {
			System.out.println("Its not");
		}

}
}
