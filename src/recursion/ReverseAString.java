package recursion;

public class ReverseAString {
  public static void main(String[] args) {
	String s="Hello";
	
	String res=reverseString(s);
	System.out.println(res);
	
}
  public static String reverseString(String s) {
	 
	  String s1="";
	  if(s.length()==1) {
		  return s.charAt(0)+""; 
	  }
	  s1=s1+s.charAt(s.length()-1);
	  s1=s1+reverseString(s.length()-1+"");
	  return s1;
	  
  }
}
