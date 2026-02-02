package arrays;

public class TwoDArray {

	public static void main(String[] args) {
	int b[][]=new int[4][2];
	
	System.out.println(b.length);
	System.out.println(b[0].length);
	
	for(int i=0;i<=1;i++) {
		for(int j=0;j<=1;j++) {
			System.out.print(b[i][j]+" ");
		}
		System.out.println("");
	}

	}

}
