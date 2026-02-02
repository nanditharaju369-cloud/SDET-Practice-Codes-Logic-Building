package oops;

public class person {
	protected String Name;
	protected int Age;
	private static int personcounter=0;
	
	
	public person(String name, int age) {
		super();
		Name = name;
		Age = age;
		personcounter++;
	}
	
	
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public int getAge() {
		return Age;
	}
	public void setAge(int age) {
		Age = age;
	}
	
	
	public static int gettotalpersoncount() {
		return personcounter;
}}
