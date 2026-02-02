package Exception_Handling;

public class Multiple_catch {

	public static void main(String[] args) {
		try {
			int i=10/0;
			int a[]=new int[3];
			System.out.println(a[4]);
			nullexception e=null;
			System.out.println(e.getName());
			
			 
					
		}
		
		catch(ArithmeticException  | NullPointerException  | ArrayIndexOutOfBoundsException e ) {
			System.out.println(e.getMessage());
		}
		
		finally {
			System.out.println("Finallyyy");
		}

	}

}
