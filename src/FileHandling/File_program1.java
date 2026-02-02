package FileHandling;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class File_program1 {

	public static void main(String[] args) {
		File f=new File("ABC.txt");
		FileReader fr=null;
		BufferedReader br;
		String line;
		int total_lines=0;
		int Total_Char=0;
		try {
			fr = new FileReader(f);
			 br=new BufferedReader(fr);
			 
			while(( line= br.readLine())!=null) {//untill last line when its null that indicates theend of lines in file
			System.out.println(line);
			total_lines++;
			Total_Char=Total_Char+line.length();
		} }
			catch (IOException e) {
			e.printStackTrace();
		}
		
		System.out.println(total_lines);
		System.out.println(Total_Char);
	}
	}


