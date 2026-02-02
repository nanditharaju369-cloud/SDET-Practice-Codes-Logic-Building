package collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class LinkedLIst {

	public static void main(String[] args) {
		LinkedList<String> ll=new LinkedList<String>();
		ArrayList<String> al=new ArrayList<String> ();
		
		//To add elements in Linkedlist
		ll.add("Vicky");
		ll.add("Rahul");
		ll.add("Shakti");
		ll.add("Vikas");
		ll.add("Nakul");
		
		al.add("Katrina");
		
		//Insert the element at particular index
		ll.add(1, "Ran");
		
		//Remove element
		ll.remove(0);
		ll.remove();//removes 1st element in the list
		boolean b=ll.remove("Rahul");//removing object	
		
		//To retrieve
		String name=ll.get(1);
		System.out.println(name);
		System.out.println(ll);
		System.out.println(b);
		//contains
		boolean c=ll.contains("Nakul");
		System.out.println(c);
		
		//Addall method
		
		ArrayList<String> nl=new ArrayList<String>();
		nl.add("bhav");
		nl.add("hghd");
		nl.add("gyyh");
		
		
		ll.addAll(nl);
		System.out.println(ll);
		System.out.println("=================");
		
		
		//Normal for loop
		for(int i=0;i<ll.size();i++) {
			System.out.println(ll.get(i));
		}
		System.out.println("==============Ad");
		//advanced for
		for(String cc:ll) {
			System.out.println(cc);
		}
		
		System.out.println("=_+_+_++_+_+_");
		ll.forEach(x->System.out.println(x));
		
		//Iterator
		Iterator tt=ll.iterator();
		while(tt.hasNext()) {
			System.out.println(tt.next());
		}
		
		
	}

}
