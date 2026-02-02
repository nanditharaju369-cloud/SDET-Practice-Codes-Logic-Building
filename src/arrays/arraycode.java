package arrays;

public class arraycode {

	public static void main(String[] args) {
		int x=10;
		int marks[]=new int[3];
		System.out.println(x);
		System.out.println(marks);
		System.out.println(marks[0]);
		System.out.println(marks.length);
		for(int index=0;index<marks.length;index++) {
			System.out.println(marks[index]);
		}
		
		marks[0]=4;
		marks[1]=6;
		marks[2]=3;
		
		for(int temp:marks) {
			System.out.println(temp);
		}

	}

}
