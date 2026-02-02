package collection;

public class ContactApp {
	private String name;
	private String contactnum;

	public ContactApp(String name, String contactnum) {
		super();
		if(Validtename(name) && ValidateContactnum(contactnum)) {
		this.name = name;
		this.contactnum = contactnum;
	}}
	private boolean Validtename(String name) {
		if(name!=null && name.matches("[a-zA-Z\\s]+")) {
			return true;
		}
		else {
			throw new IllegalArgumentException("Invalid Nabe!!!");
		}
		
	}
	
	private boolean ValidateContactnum(String contactnum) {
		if(contactnum!=null && contactnum.matches("^[\\d{10}]$")){
			return true;
		}
		else {
			throw new IllegalArgumentException("Invalid Mobile number!!!");
		}
			
			
	}
	
	

	public String getName() {
		return name;
	}

	public void setName(String name) {
		if(Validtename(name)) {
		this.name = name;
	}}

	public String getContactnum() {
		return contactnum;
	}

	public void setContactnum(String contactnum) {
		if(ValidateContactnum(contactnum)) {
		this.contactnum = contactnum;
	}
	}
	@Override
	public String toString() {
		return "ContactApp [name=" + name + ", contactnum=" + contactnum + "]";
	}
	
	


}
