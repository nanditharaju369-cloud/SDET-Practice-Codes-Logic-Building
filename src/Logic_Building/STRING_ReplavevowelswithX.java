package Logic_Building;

public class STRING_ReplavevowelswithX {

	public static void main(String[] args) {
		String input = "apple";

		char ch[] = input.toCharArray();
		for (int i = 0; i < input.length(); i++) {
			if (ch[i] == 'a' || ch[i] == 'i' || ch[i] == 'o' || ch[i] == 'u' || ch[i] == 'e') {
				input = input.replace(ch[i], 'x');
			}

		}
		System.out.println(input);

	}

}




//String input = "apple";
//StringBuilder sb = new StringBuilder(input);
//
//for(int i=0; i<sb.length(); i++){
//    char c = sb.charAt(i);
//
//    if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'){
//        sb.setCharAt(i, 'x');
//    }
//}
//
//System.out.println(sb);
//}
//}
