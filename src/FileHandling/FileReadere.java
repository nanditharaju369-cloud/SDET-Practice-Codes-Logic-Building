package FileHandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileReadere {

	public static void main(String[] args) {
		File f=new File("ABC.txt");
		int data=0;
		try {
			FileReader fr =new FileReader(f);
			try {
				
				 while(data!=-1) {
					 data=fr.read();
				System.out.print((char)data);
				 }
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	
		
	}

}
