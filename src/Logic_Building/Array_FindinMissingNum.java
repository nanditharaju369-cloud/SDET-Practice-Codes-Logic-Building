package Logic_Building;

public class Array_FindinMissingNum {

	public static void main(String[] args) {
		int a[]= {1,2,4,5,6};
		int sum=0;
		int count=0;
		
		for(int j=1;j<=6;j++) {
			count=count+j;
		}
		System.out.println(count);
		for(int i=0;i<a.length;i++) {
			sum=sum+a[i];
		}
		System.out.println(sum);
		System.out.println(count-sum);
	}

}
