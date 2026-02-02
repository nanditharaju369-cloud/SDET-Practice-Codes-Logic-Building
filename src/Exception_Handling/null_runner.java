package Exception_Handling;

public class null_runner {

	public static void main(String[] args) {
		nullexception n = null;
		
		
		try {
		System.out.println(n.getName());
		}
		
		catch(Exception w) {
			System.out.println(w.getMessage());
		}
	}

}
