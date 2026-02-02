package FileHandling;

import java.io.File;

public class directory {

	public static void main(String[] args) {
		File f=new File("Directory2");
		if(f.mkdir()){
			System.out.println("Created folder");
			System.out.println(f.isDirectory());
		}
		else {
			System.out.println("Not created");
		}
		
		

	}

}
