package Logic_Building;

public class Integer_Palindrome {

	public static void main(String[] args) {
		int num=656;
		int lastdigit=0;
		int rev = 0;
		int copy=num;
		
		while(num!=0) {
			lastdigit=num%10;
			rev=rev*10+lastdigit;
			num=num/10;
			
		}
		if(copy==rev) {
		System.out.println("It is palindrome");
		}
		else {
			System.out.println("Its not");
		}
	}

}
