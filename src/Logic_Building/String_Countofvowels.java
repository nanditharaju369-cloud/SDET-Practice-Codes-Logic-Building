package Logic_Building;

public class String_Countofvowels {

	public static void main(String[] args) {
		String str="appleee";
		int count = 0;
		
		char ch[]=str.toLowerCase().toCharArray();
		for(char v:ch) {
			if(v=='a'||v=='e'||v=='i'||v=='o'||v=='u') {
				count++;
			}
		}
		System.out.println(count);

	}

}
