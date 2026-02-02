package FileHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Filewriter {

	public static void main(String[] args) {
		File f=new File("ABC.txt");
		FileWriter fw;
		try {
			 fw=new FileWriter(f);
			 fw.write("I am Richhhh");
			 fw.close();
		} catch (IOException e) {
			
			e.printStackTrace();
		}

	}

}
