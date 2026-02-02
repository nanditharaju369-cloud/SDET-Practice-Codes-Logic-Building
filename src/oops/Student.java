package oops;

public class Student extends person {
	
	

	private String grade;
	private static int studentcounter=0;
	
	
	public Student(String name, int age, String grade) {
		super(name, age);
		this.grade = grade;
		studentcounter++;
	}

	

	public int getAge() {
		return Age;
	}

	public void setAge(int age) {
		if(age<=21 && age>=10) {
		this.Age = age;
		}
		else
			System.out.println("Invalid age");
	}

	
	public String getName() {
		return Name;
	}

	public void setName(String name) {
		this.Name = name;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		if(grade =="A" || grade =="B" || grade=="C") {
		this.grade = grade;
	}
		else {
			System.out.println("Invalid grade!!");
		}

}
	
	public void gradecalculations() {
		if(percentage==0) {
			grade="Cannot be calculated";
		}
		else {
			grade=GradePolicy.calculateGrade(percentage);
		}
	}
	
	public static int getstudentcount() {
		return studentcounter;
	}
}
