package collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IterationAL {

	public static void main(String[] args) {
		List<Integer> al=new ArrayList<Integer>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		
		for(int i=0;i<al.size();i++) {
			System.out.println(al.get(i));
		}
		
		for(Integer ele:al) {
			System.out.println(ele);
		}
		System.out.println("================== ");
		
		Iterator<Integer> num=al.iterator();
		while(num.hasNext()) {
			Integer aa=num.next();
			System.out.println(aa);
		}
		
		System.out.println("---------------");
		al.forEach(x->System.out.println(x));

	}

}
