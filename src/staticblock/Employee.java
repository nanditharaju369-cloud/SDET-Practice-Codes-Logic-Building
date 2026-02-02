package staticblock;

public class Employee {

	
	private String name;
	public static String CompanyName;
	
	
	static {
		CompanyName="Infosys";
		System.out.println("Im in thestatic block");
	}

	public Employee(String name) {
		super();
		this.name = name;
		System.out.println("Constructor called");
	} 

	//System.out.println(this.name);
	
}
