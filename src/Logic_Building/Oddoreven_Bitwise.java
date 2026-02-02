package Logic_Building;

public class Oddoreven_Bitwise {

	public static void main(String[] args) {
		int num=566;
		//when number is & with 1 and last bit always gives 0
		//111
		//001
		//001---when 1 and 1 then it gives 1 , when 0 comes then its 0 only
		if((num&1)==0) {
			System.out.println("Its even");
		}
		else if((num&1)==1) {
			System.out.println("Its odd");
		}

	}

}
