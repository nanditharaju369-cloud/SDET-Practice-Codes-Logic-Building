package Array_Objects;

public class Contact_Runner {

	public static void main(String[] args) {
		Contact C1 = new Contact("Roh", "6765676567");

		System.out.println(C1);
		
		Contact c[]=new Contact[3];
		c[0] =new Contact("aga","8787654567");
		c[1]=new Contact("raha","9767654567");
		c[2]=new Contact("Maad","6787654567");
		
		for(Contact x:c) {
			System.out.println(x);
		}

	}

}
