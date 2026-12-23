package filehandling;

import java.io.File;
import java.io.IOException;

public class CreateFil {
 public static void main(String[] args) throws IOException {
	
	 File file=new File("bar.txt");
	 
	 if(file.createNewFile()) {
		 System.out.println("file created success fully");
	 }
	 else {
		 System.out.println("file already exists");
	 }
}
}
