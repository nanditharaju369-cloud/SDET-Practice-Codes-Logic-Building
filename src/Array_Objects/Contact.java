package Array_Objects;

public class Contact {
	private String name;
	private String Contact_number;

	public Contact(String name, String contact_number) {
		if (ValidatePhone(contact_number) && ValidateName(name)) {
			this.name = name;
			Contact_number = contact_number;
		}
	}

	private boolean ValidateName(String name) {
		if (name != null && name.matches("[a-zA-Z\\s]+")) {
			return true;

		}

		else {
			throw new IllegalArgumentException("Invalid Name entered");

		}
	}

	private boolean ValidatePhone(String contact_number) {
		if (contact_number.matches("^[0-9]{10}$")) {// \\d{10}
			return true;
		}

		else {
			throw new IllegalArgumentException("Invalid phone number");

		}
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getContact_number() {
		return Contact_number;
	}

	public void setContact_number(String contact_number) {
		Contact_number = contact_number;
	}

	@Override
	public String toString() {
		return "Contact [name=" + name + ", Contact_number=" + Contact_number + "]";
	}

}
