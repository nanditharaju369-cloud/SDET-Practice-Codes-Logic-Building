package collection;

import java.util.ArrayList;
import java.util.List;

import Array_Objects.Contact;

public class ContactManager {
private List<Contact> cl=new ArrayList<Contact>();

public void Addcontact(Contact contacttoadd) {
	if(cl.add(contacttoadd)) {
		System.out.println("Added successfully!!");
	}
	else {
		System.out.println("Not added");
	}
}
	
	public void ShowAllContacts() {
		for(Contact e:cl) {
			System.out.println(e.getName()+"  "+e.getContact_number());
		}
	}
	
	public void Searchcontact(String nameorcontact) {
		int contindex=-1;
		for(int index=0;index<cl.size();index++){
			Contact data=cl.get(index);
			if(data.getName().equalsIgnoreCase(nameorcontact)|| (data.getContact_number().equalsIgnoreCase(nameorcontact))) {
				contindex=index;
				break;
			}
		}
		
		if(contindex==-1) {
			System.out.println("Contact not found");
		}
		
		else {
			System.out.println(cl.get(contindex));
		}
	}
	
	
	public void Updatecontact(String nameorcontact, Contact updatecontactinfo) {
		int contindex=-1;
		for(int index=0;index<cl.size();index++){
			Contact data=cl.get(index);
			if(data.getName().equalsIgnoreCase(nameorcontact)|| (data.getContact_number().equalsIgnoreCase(nameorcontact))) {
				contindex=index;
				break;
			}
		}
		
		if(contindex==-1) {
			System.out.println("Contact not found");
		}
		
		else {
			System.out.println(cl.set(contindex, updatecontactinfo));
			System.out.println("Contact updated successfully");
		}
	}
	
	
	public void Removecontact(String nameorcontact) {
		int contindex=-1;
		for(int index=0;index<cl.size();index++){
			Contact data=cl.get(index);
			if(data.getName().equalsIgnoreCase(nameorcontact)|| (data.getContact_number().equalsIgnoreCase(nameorcontact))) {
				contindex=index;
				break;
			}
		}
		
		if(contindex==-1) {
			System.out.println("Contact not found");
		}
		
		else {
			System.out.println(cl.remove(contindex));
			System.out.println("Contact Removed successfully");
		}
	}
	
	




}
