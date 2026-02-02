package Logic_Building;

public class Array_ReverseEfficient {

	public static void main(String[] args) {
		int a[]= {55,67,34,45,33};
		int left=0;
		int right=a.length-1;
		int temp;
		while(right>left) {//4>3
			temp=a[left];
			a[left]=a[right];
			a[right]=temp;
			right--;
			left++;
		}
		
		for(int ele:a) {
			System.out.print(ele+" ");
		}
	}

}
