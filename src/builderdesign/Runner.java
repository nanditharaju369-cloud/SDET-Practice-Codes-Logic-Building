package builderdesign;

public class Runner {

	public static void main(String[] args) {
		emp e1=new emp(778,"Nans",45000);
		System.out.println(e1);
		
		emp e2=new emp.Builder().Name("hamss").salary(56789).empid(544).build();
	}

}
