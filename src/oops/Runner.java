package oops;

public class Runner {

	public static void main(String[] args) {
		
		
		person s1=new  Student("sham",23,'A');
		
		person t1=new Teacher("Ram",30,"9986645133","656, Main Road","teacher","T676","Maths",6);
		
		System.out.println(person.gettotalpersoncount());
		System.out.println(Student.getstudentcount());
		System.out.println(Teacher.getteachercount());
		//Student s=new Student("sham",23,'A');
	
		//Teacher t1=new Teacher("Ram",30,"9986645133","656, Main Road","teacher","T676","Maths",6);
		//t1.Disply_Teacher();
}
	
}
