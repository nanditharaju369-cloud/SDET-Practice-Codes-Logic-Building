package Exception_Handling;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class File_Exception {

	public static void main(String[] args) {
		File f=new File("Demo.txt"); 
		
		
		
		FileReader fr;
		BufferedReader br = null;
		String data = null;
		
		try {
			 fr=new FileReader(f);
			 br=new BufferedReader(fr);
			 data=br.readLine();
			
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		finally {
			try {
				br.close();
			} catch (IOException e) {
				
				e.printStackTrace();
			}
		}
		
		System.out.println(data);

	}

}
