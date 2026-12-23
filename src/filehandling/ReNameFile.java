 package filehandling;

import java.io.File;
import java.io.IOException;

public class ReNameFile {
public static void main(String[] args) throws IOException {
	File f=new File("C:\\Users\\HP\\OneDrive\\Desktop\\barish.txt");
	File f1=new File("C:\\Users\\HP\\OneDrive\\Desktop\\subha.txt");
	if(f.exists()) {
		System.out.println(f.renameTo(f1));
	}
	
}   
}

