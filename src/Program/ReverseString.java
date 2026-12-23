package Program;

public class ReverseString {
    public static void main(String[] args) {
		String str="java is easy";
		String sol="";
		
		String res[]=str.split(" ");
	for(int i=0;i<res.length;i++) {
		char ch[]=res[i].toCharArray();
		for(int j=ch.length-1;j>=0;j--) {
			sol+=ch[j];
			
		}
	  
	}
	System.out.println(sol);
	}
}
