package Logic_Building;

public class ReverseonlyLetters_2Pointers {

	public static void main(String[] args) {
		String input="211ab2cd";
		char ch[]=input.toCharArray();
		int left=0;
		int right=ch.length-1;
		while(left<right) {
			if(!Character.isAlphabetic(ch[left])) {
				left++;
			}
			else if(!Character.isAlphabetic(ch[right])) {
				right--;
			}
			else {
				char temp=ch[left];
				ch[left]=ch[right];
				ch[right]=temp;
				left++;
				right--;
				
			}
		}
		//converting char to string
		System.out.println(new String(ch));
		
	}

}
