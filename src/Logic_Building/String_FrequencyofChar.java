package Logic_Building;

import java.util.HashMap;
import java.util.Map.Entry;

public class String_FrequencyofChar {

	public static void main(String[] args) {
		String str="madam";
		char c[]=str.toCharArray();
		HashMap<Character, Integer> freq=new HashMap<Character, Integer>();
		
		for(char v:c) {
			freq.put(v, freq.getOrDefault(v, 0)+1);
		}
		
		for(Entry<Character, Integer> item:freq.entrySet()) {
			System.out.println(item.getKey()+" "+item.getValue());	
			}
	}

}
