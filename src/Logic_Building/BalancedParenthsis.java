package Logic_Building;

public class BalancedParenthsis {

	public static void main(String[] args) {
		String str="(()))";
		Boolean blo=BalancedPara(str);
		System.out.println(blo);

	}

	private static Boolean BalancedPara(String str) {
		int count=0;
		for(char ch:str.toCharArray()) {
			if(ch=='(') {
				count++;
			}
			else if(ch==')') {
				count--;
			}
		}
		if(count<0) {
		return false;
	}
		
		return count==0;

}
}
