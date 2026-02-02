package Exception_Handling;

public class Sample {

	public static void main(String[] args)throws ArithmeticException {
		System.out.println("Lin 1");
		
		try {
		int result=10/0;
		}
		
		catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("Lin 2");
		System.out.println("Lin 3");
	

}
}
