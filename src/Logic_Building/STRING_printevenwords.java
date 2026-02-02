package Logic_Building;

public class STRING_printevenwords {

	public static void main(String[] args) {
		String str="I am rich person forevr till i die for tyo";
		String arr[]=str.split(" ");
		for(int i=0;i<=arr.length-1;i++) {
			if(arr[i].length()%2==0) {
				System.out.println(arr[i]);
			}
			
		}

	}

}
