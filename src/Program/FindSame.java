package Program;

public class FindSame {
  public static void main(String[] args) {
	String s="abcdeabcghiabcdef";
	String key="abc";
	replace1(s,key);
	
}
  public static void replace1(String str,String key) {
	  String temp=str.replace(key, "");   
	  int remove=str.length()-temp.length();
	  int op=remove/key.length();
	  System.out.println(op);
	  
  }
}
//WAp to find out same String a given in an input string
