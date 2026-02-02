package Logic_Building;

public class STRING_separatenumericfromalphabet {

	public static void main(String[] args) {
		String input = "raj123h";
		String alpha="";
		String digits = "";
		char ch[] = input.toCharArray();
		for (char c : ch) {
				if(Character.isAlphabetic(c)){
					alpha=alpha+c;
				}
					else {
						digits=digits+c;
					}
				
				
				}
		System.out.println(alpha);
		System.out.println(digits);
		}
	}


