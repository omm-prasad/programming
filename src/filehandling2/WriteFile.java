package filehandling2;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
  public static void main(String[] args) throws IOException {
	FileWriter w=new FileWriter("C:\\Users\\HP\\OneDrive\\Desktop\\subhasmita.txt");
	
	w.write("hii i miss u baby barish");
	w.close();
	System.out.println("written successfully");
}
}
