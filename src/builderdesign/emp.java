package builderdesign;

public class emp {
	private int empid;
	private String Name;
	private double salary;
	public emp(int empid, String name, double salary) {
		super();
		this.empid = empid;
		Name = name;
		this.salary = salary;
	}

	public int getEmpid() {
		return empid;
	}

	public void setEmpid(int empid) {
		this.empid = empid;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "emp [empid=" + empid + ", Name=" + Name + ", salary=" + salary + "]";
	}
	
	
	public static class Builder{
		private int empid;
		private String Name;
		private double salary;
		
		public void setEmpid(int empid) {
			this.empid = empid;
		}
		
		public void Salary(double salary) {
			this.salary = salary;
		
	}
		public void Name(String name) {
			Name = name;
		}
		
		public emp build() {
			emp e1=new emp(empid,Name,salary);
			return e1;
		}

}
}
