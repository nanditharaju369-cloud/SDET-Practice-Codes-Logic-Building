package oops;

public class Teacher extends person {

	private String Contact_Number;
	private String Address;
	private String Professional_Details;
	private String Employee_ID;
	private String Subject;
	private int Years_of_experience;
	private double Salary;
	private static final double BASE_SALARY=30000;
	private static final double EXP_BONUS=2000;
	private static int taechercount=0;


	
	
	
	

	public Teacher(String name, int age, String contact_Number, String address, String professional_Details,
			String employee_ID, String subject, int years_of_experience) {
		super(name, age);
		
		if (Validate_age(age) && Validate_Contact(contact_Number) && validate_address(address)
				&& Validate_EmpID(employee_ID) && validate_Subject(subject)
				&& validate_experience(years_of_experience)) {
		this.Contact_Number = contact_Number;
		this.Address = address;
		this.Professional_Details = professional_Details;
		this.Employee_ID = employee_ID;
		this.Subject = subject;
		this.Years_of_experience = years_of_experience;
	
		calculate_salary();
		taechercount++;
	}
	}





	public boolean Validate_age(int age) {
		if (age >= 21 && age <= 65) {
			return true;
		} else {
			System.err.println("Invalid Teacher age!!");
			return false;
		}

	}

	public boolean Validate_Contact(String contact) {
		if (contact.matches("\\d{10}") && contact != null) {
			return true;
		} else {
			System.err.println("Invalid contact number");
			return false;
		}
	}

	public boolean validate_address(String Address) {
		if (!Address.isEmpty()) {
			return true;

		} else {
			System.err.println("Address is empty!!");
			return false;
		}
	}

	public boolean Validate_EmpID(String empid) {
		if (empid.matches("T\\d{3}")) {
			return true;
		} else {
			System.err.println("Invalid Emp ID!!!");
			return false;
		}
	}

	public boolean validate_Subject(String subject) {
		if (!subject.isEmpty()) {
			return true;

		} else {
			System.err.println("subject is empty!!");
			return false;
		}
	}

	public boolean validate_experience(int experience) {
		if (experience >= 0 && experience <= 35) {
			return true;
		} else {
			System.err.println("Invalid experience!!!");
			return false;
		}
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
		if(Validate_age(age)) {
		Age = age;
	}}

	public String getContact_Number() {
		return Contact_Number;
	}

	public void setContact_Number(String contact_Number) {
		if(Validate_Contact(contact_Number)) {
		Contact_Number = contact_Number;
	}}

	public String getAddress() {
		return Address;
	}

	public void setAddress(String address) {
		if(validate_address(address)) {
		Address = address;
	}}

	public String getProfessional_Details() {
		return Professional_Details;
	}

	public void setProfessional_Details(String professional_Details) {
		Professional_Details = professional_Details;
	}

	public String getEmployee_ID() {
		return Employee_ID;
	}

	public void setEmployee_ID(String employee_ID) {
		if(Validate_EmpID(employee_ID)) {
		Employee_ID = employee_ID;
	}}

	public String getSubject() {
		return Subject;
	}

	public void setSubject(String subject) {
		if(validate_Subject(subject))
		Subject = subject;
	}

	public int getYears_of_experience() {
		return Years_of_experience;
	}

	public void setYears_of_experience(int years_of_experience) {
		if(validate_experience(years_of_experience)) {
		Years_of_experience = years_of_experience;
	}}

	public double getSalary() {
		return Salary;
	}
	
	private void  calculate_salary() {
		Salary=BASE_SALARY+(Years_of_experience*EXP_BONUS);
	}
	
	public void Disply_Teacher() {
		System.out.println("============Teacher Info===========");
		System.out.println("Teacher Name:"+Name);
		System.out.println("Teacher Age:"+Age);
		System.out.println("Teacher Contact_Number:"+Contact_Number);
		System.out.println("Teacher Employee_ID:"+Employee_ID);
		System.out.println("Teacher Subject:"+Subject);
		System.out.println("Teacher Years_of_experience:"+Years_of_experience);
		System.out.println("Teacher Salary:" +"$"+Salary);
		System.out.println("====================================");
	}

	@Override
	public String toString() {
		return "Teacher [Name=" + Name + ", Age=" + Age + ", Contact_Number=" + Contact_Number + ", Address=" + Address
				+ ", Professional_Details=" + Professional_Details + ", Employee_ID=" + Employee_ID + ", Subject="
				+ Subject + ", Years_of_experience=" + Years_of_experience + ", Salary=" + Salary + "]";
	}
	
	public static int getteachercount() {
		return taechercount;
	}
	
}
