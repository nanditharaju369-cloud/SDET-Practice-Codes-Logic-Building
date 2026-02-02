package Logic_Building;

public class Array_2ndLargest {

	public static void main(String[] args) {
		int a[]= {10,40,30,60};
		int large=a[0];
		int secondLarge=Integer.MIN_VALUE;
		
		
		for(int i=0;i<a.length;i++) {
			if(a[i]>large) {
				
				secondLarge=large;//passing old max to second max
				large=a[i];
			}
			else if(a[i]>secondLarge && a[i]!=large) {
				secondLarge=a[i];
			}
		}
		System.out.println(large);
		System.out.println(secondLarge);

	}

}
