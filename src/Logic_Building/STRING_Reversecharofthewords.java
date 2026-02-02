package Logic_Building;

public class STRING_Reversecharofthewords {
		public  static void main(String args[]) {
			String input="this is fun";
			StringBuilder sb=new StringBuilder();
			String arr[]=input.split(" ");
			for(String item:arr) {
				for(int i=item.length()-1;i>=0;i--) {
					sb.append(item.charAt(i));
				}
				sb.append(" ");
			}
			System.out.println(sb.toString());
		}
}
