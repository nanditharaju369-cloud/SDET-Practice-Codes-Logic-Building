package Exception_Handling;

public class CustomException {

	private String name;
	private int age;
	
	
	public CustomException(String name, int age) {
		super();
		if(validateAge(age)&& validateName(name)){
		this.name = name;
		this.age = age;
	}}

	
	public boolean validateAge(int age) {
		if(age>=18 & age<=45) {
			return true;
		}
		else {
			//throw new IllegalArgumentException("Invalid Age!!");
			
			try {
			throw new InvaldAgeException("Invalid age");
		}
			
			catch(InvaldAgeException e){
				System.err.println(e.getMessage());
				e.printStackTrace();;
			}
			return false;
	}
		}
	
	
	
	public boolean validateName(String name) {
		
		if(name==null & name.trim().isEmpty()) {
			throw new CustomRuntime("Invalid name!!!");
		}
		
		else if(!name.matches("[a-zA-Z\\s]+")){//only alphabets and spaces allowd
			throw new CustomRuntime("Only alphabet allowed");
			
		}
		else {
			return true;
		}
	}

	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		this.age = age;
	}


	@Override
	public String toString() {
		return "CustomException [name=" + name + ", age=" + age + "]";
	}
	
	

}
