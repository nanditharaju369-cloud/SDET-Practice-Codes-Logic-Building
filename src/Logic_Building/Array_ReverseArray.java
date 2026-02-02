package Logic_Building;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Array_ReverseArray {

	public static void main(String[] args) {
		int a[]= {16,45,65,78};
		List<Integer> oup=new ArrayList<Integer>();

		
		for(int i=a.length-1;i>=0;i--) {
			oup.add(a[i]);
		}
		
		System.out.println(Arrays.toString((oup.toArray())));
	}

}
