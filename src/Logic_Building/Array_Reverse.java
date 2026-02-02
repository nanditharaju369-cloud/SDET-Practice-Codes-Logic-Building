package Logic_Building;

public class Array_Reverse {

	public static void main(String[] args) {
		int input[]= {23,54,32,45};
		int revinp[]=new int[input.length];
		int revindex=0;
		
		for(int i=input.length-1;i>=0;i--) {
			revinp[revindex]=input[i];
			revindex++;
		}
		input=revinp;//assign back to Original array
		for(int in:input) {
			System.out.println(in);
		}

	}

}
