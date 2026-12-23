package filehandling2;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;

public class CopyFileData {
public static void main(String[] args) throws IOException {
	FileReader f=new FileReader("C:\\Users\\HP\\OneDrive\\Desktop\\darlo.txt");
	FileOutputStream f1=new FileOutputStream ("C:\\Users\\HP\\OneDrive\\Desktop\\chiku.txt");
	
	int i;
	
	while((i=f.read())!=-1) {
		f1.write((char)i);
}
	System.out.println("copy the data sucessfully");

}
}
