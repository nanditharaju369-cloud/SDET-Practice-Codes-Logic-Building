package Logic_Building;

public class STRING_NameShortner {

	public static void main(String[] args) {
		String name="Jaya prakah rai";
		StringBuilder sb=new StringBuilder();
		String str[]=name.split(" ");
		
		for(int i=0;i<str.length-1;i++) {
			sb.append(str[i].charAt(0));
			sb.append(". ");
		}
		sb.append(str[str.length-1]);
		System.out.println(sb.toString());

	}

}
