package filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class FileWrite {
  public static void main(String[] args) throws IOException {
	try {
		FileWriter f=new FileWriter("C:\\Users\\HP\\OneDrive\\Desktop\\barish.txt");
		try {
		f.write("Hii bhubaneswar i love you");
		System.out.println("Write sucessfullly");
		}finally{
			f.close();   
		}     
	}catch(IOException e) {
		System.out.println("file is not exist");                         
	}   
}
}
