package filehandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class CreateFile {
public static void main(String[] args) throws IOException {
	
	try {
		FileReader f=new FileReader("C:\\Users\\HP\\OneDrive\\Desktop\\barish.txt");
		int i;
		while((i=f.read())!=-1) {
			System.out.print((char)i);
		}
	}catch(IOException e) {
		System.out.println("file is not exist");
	}
}
}
 