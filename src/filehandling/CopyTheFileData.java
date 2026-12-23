package filehandling;


import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;

public class CopyTheFileData {
	public static void main(String[] args) throws IOException {
           FileReader r=new FileReader("C:\\Users\\HP\\OneDrive\\Desktop\\subha.txt");
           FileOutputStream w=new FileOutputStream("C:\\Users\\HP\\OneDrive\\Desktop\\kukura.txt");
           		
        int i;
           while((i=r.read())!=-1) {
        	      w.write((char)i);;
           }
           System.out.println("Copy the data successfully");
	}
}
