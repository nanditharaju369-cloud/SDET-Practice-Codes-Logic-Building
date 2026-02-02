package Logic_Building;

import java.util.HashMap;
import java.util.Map.Entry;

public class HashMap_freqofspecial {

	public static void main(String[] args) {
		String str="mfd&6g#g#!";
		char spec[]=str.toCharArray();
		HashMap<Character, Integer> freq=new HashMap<Character, Integer>();
		for(char v:spec) {
		//	if(!Character.isDigit(v) && !Character.isAlphabetic(v)) {
				if(!Character.isLetterOrDigit(v)) {
				freq.put(v, freq.getOrDefault(v, 0)+1);
			}
		}
		
		for(Entry<Character, Integer> t:freq.entrySet()) {
			System.out.println(t.getKey()+" "+t.getValue());
		}

	}

}
