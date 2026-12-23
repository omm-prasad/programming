package Program;

public class Length {
public static void main(String[] args) {
	String str="abcde";
	findlength(str,0,0);
}
public static void findlength(String str,int index,int count) {
	
	if(index==str.length()) {
		System.out.println(count);
		return ;
	}
//	count++;
	findlength(str,index+1,count++);
}
}
