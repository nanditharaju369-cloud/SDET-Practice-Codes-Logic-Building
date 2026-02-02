package Exception_Handling;

public class nullexception {

	
	private String name;

	public nullexception(String name) {
		super();
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "nullexception [name=" + name + "]";
	}
	
	
	
}
