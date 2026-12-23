package homework;

public class FindTheLength {
public static void main(String[] args) {
	String s="baby";
	char ch[]=s.toCharArray();
	int count=0;
	for(char ch1:ch) {
		count++;
	}
	System.out.println("String length is :=>"+count);
}
}
