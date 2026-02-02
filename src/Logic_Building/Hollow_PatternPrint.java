package Logic_Building;

public class Hollow_PatternPrint {

	public static void main(String[] args) {
		int num=5;
		for(int i=1;i<=num;i++) {
			for(int j=1;j<=i;j++) {
				if((j==1) ||(j==i)||(i==num)){
					System.out.print(j);
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}

	}

}
