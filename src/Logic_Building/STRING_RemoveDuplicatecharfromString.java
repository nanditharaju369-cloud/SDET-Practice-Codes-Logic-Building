package Logic_Building;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

public class STRING_RemoveDuplicatecharfromString {

	public static void main(String[] args) {
		String str="Java";
		char arr[]=str.toCharArray();
		//String res = " ";
		//coz String is immutable as eachcharacter gets added it creates new in memory
		StringBuilder sb=new StringBuilder();
		Set<Character> sh=new LinkedHashSet<Character>();
		for(char dup:arr) {
			if(sh.add(dup)) {
				sb.append(dup);
			}
		}
		
		System.out.println(sb);
		
		
		

	}

}
