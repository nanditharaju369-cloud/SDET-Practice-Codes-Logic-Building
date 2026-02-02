package Logic_Building;

import java.util.ArrayList;
import java.util.List;

public class firstnlastOccurenceofchar {

	public static void main(String[] args) {
		String input = "ramayana";
		int fi = input.indexOf('a');
		int la = input.lastIndexOf('a');
		List<Integer> ls = new ArrayList<Integer>();
		StringBuilder sb = new StringBuilder(input);
		for (int i = 0; i < sb.length(); i++) {
			if (sb.charAt(i) == 'a') {
				ls.add(i);
			}
		}
		System.out.println(ls);
		System.out.println("First =" + ls.get(0));
		System.out.println("Last =" + ls.get(ls.size() - 1));
System.out.println(fi);
System.out.println(la);
	}

}
