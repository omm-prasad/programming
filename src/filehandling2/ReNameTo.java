package filehandling2;

import java.io.File;

public class ReNameTo {
  public static void main(String[] args) {
	File f=new File("C:\\Users\\HP\\OneDrive\\Desktop\\subhasmita.txt");
	File f1=new File("C:\\Users\\HP\\OneDrive\\Desktop\\darlo.txt");
	
	if(f.exists()) {
		System.out.println(f.renameTo(f1));
	}
	
}
}
