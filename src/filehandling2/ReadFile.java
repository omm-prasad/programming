package filehandling2;

import java.io.FileReader;
import java.io.IOException;

public class ReadFile {
public static void main(String[] args) throws IOException {
	FileReader r=new FileReader("C:\\Users\\HP\\OneDrive\\Desktop\\subhasmita.txt");
	int i;
	while((i=r.read())!=-1) {
	System.out.print((char)i);
	
	}
}
}
