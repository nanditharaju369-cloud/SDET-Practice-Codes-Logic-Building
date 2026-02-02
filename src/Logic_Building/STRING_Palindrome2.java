package Logic_Building;

public class STRING_Palindrome2 {

	public static void main(String[] args) {
		String str="radam";
		char ch[]=str.toCharArray();
		StringBuilder sb=new StringBuilder();
		
		for(int i=ch.length-1;i>=0;i--) {
			sb.append(ch[i]);
		}
		if(sb.toString().equals(str)) {
			System.out.println("Its palindrome");
		}
		else {
			System.out.println("Its not");
		}

	}

}
