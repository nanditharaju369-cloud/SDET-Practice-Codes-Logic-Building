package collection;

import java.util.ArrayList;

import Array_Objects.Contact;

public class ContactRunner {

	public static void main(String[] args) {
		Contact C1=new Contact("Ram","8876765676");
		Contact C2=new Contact("Sam","9976765676");
		Contact C3=new Contact("Ham","7776765676");
		
		ArrayList<Contact> al=new ArrayList<Contact>();
		al.add(C1);
		al.add(C2);
		al.add(C3);
		al.add(new Contact("dam","7876567876"));
		
		//System.out.println(al);
		al.forEach(x->System.out.println(x));
		
		//Update Contact
		int contactIndex=-1;
		for(int index=0;index<al.size();index++) {
			Contact result=al.get(index);
			if(result.getName().equalsIgnoreCase("Ram")) {
				contactIndex=index;
				break;
			}
		}
		
		System.out.println("Found at Index"+contactIndex );
		if(contactIndex!=-1) {
			al.set(contactIndex, new Contact("Ram","5565456767"));
		}
		
		al.forEach(x->System.out.println(x));
		
		System.out.println("=========================");
		
		//Remove Contact
		int contactIndexR=-1;
		for(int index=0;index<al.size();index++) {
			Contact result=al.get(index);
			if(result.getName().equalsIgnoreCase("Ram")) {
				contactIndexR=index;
				break;
			}
		}
		
		System.out.println("Found at Index"+contactIndex );
		if(contactIndex!=-1) {
			al.remove(contactIndexR);
		}
		
		al.forEach(x->System.out.println(x));
		
	}

}
