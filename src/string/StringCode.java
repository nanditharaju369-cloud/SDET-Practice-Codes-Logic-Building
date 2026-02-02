package string;

public class StringCode {

	public static void main(String[] args) {
		
int i=10;
int j=10;
String str="Jatin";
String mtr="jatin";
String s=null;
System.out.println(s.isEmpty());

System.out.println(str.hashCode());
System.out.println(mtr.hashCode());
System.out.println(i==j);//true
System.out.println(str==mtr);//false
System.out.println(str.equals(mtr));//false
	}

}
