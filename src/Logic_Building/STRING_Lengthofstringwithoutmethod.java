package Logic_Building;

public class STRING_Lengthofstringwithoutmethod {

	public static void main(String[] args) {
		String data="helltyo";
		char ch[]=data.toCharArray();
		int  count=0;;
		for(char c:ch) {
			count++;
		}
		System.out.println(count);
	}

}
