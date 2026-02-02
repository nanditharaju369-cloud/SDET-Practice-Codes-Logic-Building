package Logic_Building;

public class Array_MoveZerostoend {

	public static void main(String[] args) {
		int a[]= {0,6,5,0,8,0};
		int j=0;
		int temp;
		
		for(int i=0;i<a.length;i++) {
			if(a[i]!=0) {
				temp=a[i];//5
				a[i]=a[j];//0
				a[j]=temp;//6
				j++;//{6,0,5,0,8,0}
			}
		}
		for(int ele:a) {
			System.out.print(ele+" ");
		}

	}

}
