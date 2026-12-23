package filehandling2;

import java.io.File;
import java.io.IOException;

public class CreateFile {
  public static void main(String[] args) throws IOException {
	File f=new File("C:\\Users\\HP\\OneDrive\\Desktop\\subhasmita.txt");
	if(f.createNewFile()) {
		System.out.println("File created succesully");
	}
	else {
		System.out.println("file is already exists");
	}
}
}
