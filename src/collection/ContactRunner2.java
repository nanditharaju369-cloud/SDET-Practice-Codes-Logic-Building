package collection;

import java.util.ArrayList;

import Array_Objects.Contact;

public class ContactRunner2 {

	public static void main(String[] args) {
	ContactManager cm=new ContactManager();
	cm.Addcontact(new Contact("gam","6676787678"));
	cm.Addcontact(new Contact("Tah","7777778767"));
	cm.Addcontact(new Contact("gff","8888888888"));
	cm.ShowAllContacts();
	cm.Searchcontact("gam");
	cm.Updatecontact("gam",  new Contact("gam","5555667676"));
	cm.ShowAllContacts();
	cm.Removecontact("gam");
	cm.ShowAllContacts();	
	}

}
