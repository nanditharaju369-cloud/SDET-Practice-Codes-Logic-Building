package Exception_Handling;

public class arrayexception {

	public static void main(String[] args) {
		int a[]=new int[3];
		a[0]=3;
		a[1]=5;
		a[2]=6;
		try {
		a[3]=8;
		}
		
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		for(int i:a) {
			System.out.println(i);
		}

	}

}
