package Logic_Building;

public class STRING_Lengthoflastword {

	public static void main(String[] args) {
		String str="   I am wealthy   person lasy   ";
		String arr[]=str.trim().split(" ");
		int last=arr.length-1;
		System.out.println(arr[last]);
		String lastword=arr[last];
		
		System.out.println(lastword.length());
		
		System.out.println("-------------------------------");
		//without trim and length function
		String sent="I am rich till i reachyyy   ";
		char a[]=sent.toCharArray();
		int count=0;
		for(int i=a.length-1;i>=0;i--) {
			  if (a[i] == ' ' && count == 0) {
			        continue; // skip trailing spaces
			    }
			
			if(a[i]!=' ') {
				count++;
			} 
			else if(count>0){//we got space after character mean thats the end of word
				System.out.println(count);
				break;
			}
			
			
		}
		
	}

}
