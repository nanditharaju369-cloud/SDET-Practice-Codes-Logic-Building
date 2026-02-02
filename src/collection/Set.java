package collection;

import java.util.ArrayList;
import java.util.HashSet;

public class Set {

	public static void main(String[] args) {
		HashSet<String> h=new HashSet<String>();
		h.add("Ram");
		h.add("Uday");
		h.add("Ravi");
		h.add("ravi");
		h.add(null);
		h.add(null);
		System.out.println(h);
		
		//converting to set to list
		ArrayList<String> al=new ArrayList<String>(h);
		System.out.println(al);
		System.out.println(al.get(0));
	}

}
