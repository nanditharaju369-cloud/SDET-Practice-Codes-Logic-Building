package FileHandling;

import java.io.File;
import java.io.IOException;

public class Filesample {

	public static void main(String[] args) {
		File f=new File("C:\\Users\\Nanditha\\eclipse-workspace\\SDET_Jatin\\Demo.txt");
		File newfile=new File("C:\\Users\\Nanditha\\eclipse-workspace\\SDET_Jatin\\BC.txt");
		boolean res=f.exists();
		
		try {
			if(newfile.createNewFile()) {
				System.out.println(newfile.getName()+"File created");
			}
			else {
				System.out.println("File already exists with name"+newfile.getName());
			}
		} catch (IOException e) {
			System.err.println(newfile.getName()+"File is not present");
			e.printStackTrace();
		}
		
	if(f.exists()) {
		System.out.println(f.getName()+" File is presnt");
		System.out.println(f.getAbsolutePath());
	}
	
	else {
		System.out.println("File not present");
	}
	
	if(newfile.delete()){
		System.out.println("File deleted"+newfile.getName());
	}
	else {
		System.out.println("Not deleted");
	}
	}

}
