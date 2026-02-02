package collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ArrayvsAL {

	public static void main(String[] args) {
		int num[]=new int[5];
		ArrayList<Integer> al=new ArrayList<Integer>();
		num[0]=10;
		num[1]=24;
		num[2]=34;
		num[3]=54;
		num[4]=74;
		
		al.add(20);
		al.add(44);
		al.add(66);
		al.add(11);
		al.add(99);
		
		System.out.println(Arrays.toString(num));
		System.out.println(al);
		al.add(1, 445);
		al.set(1, 555);
		System.out.println(al);
		System.out.println(al.get(2));
		
		al.remove(new Integer(99));
		System.out.println(al);
		
		Collections.sort(al);
		System.out.println(al);

	}

}
