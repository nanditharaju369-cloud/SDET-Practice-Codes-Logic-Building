package Exception_Handling;

public class custom_runner {

	public static void main(String[] args) {
		CustomException Ce=new CustomException("Uday77",25);
		System.out.println(Ce);
		
		CustomException Ce1=new CustomException("Uday77",-25);
		System.out.println(Ce1);
	}

}
