package Logic_Building;

public class ReverseNumber {

	public static void main(String[] args) {
		int num=433;
		int lastDigit;
		int reversenum = 0;
		
		while(num!=0) {
			lastDigit=num%10;//reminder
			
			//overflow and unederflow checks
			if (reversenum > Integer.MAX_VALUE / 10 ||
					   (reversenum == Integer.MAX_VALUE / 10 && lastDigit > 7)) {
					    System.out.println(0);
					  System.exit(0);
			}
			
			if (reversenum < Integer.MIN_VALUE / 10 ||
					   (reversenum == Integer.MIN_VALUE / 10 && lastDigit < -8)) {
					    System.out.println(0);
					    System.exit(0);
					}
			reversenum=reversenum*10+lastDigit;
			num=num/10;//quotient
		}
		
		System.out.println(reversenum);
		System.out.println(Integer.MAX_VALUE);
	}

}
