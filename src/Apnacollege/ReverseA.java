package Apnacollege;

public class ReverseA {
  public static void main(String[] args) {
	String s="abcde";
	String res=reverseAString(s,0);
	System.out.println(res);
}
  public static String reverseAString(String s,int n) {
	  String s1="";
	  if(n==s.length()-1) {
		  s1=s1+s.charAt(n);
		  return s1;
	  }
	  s1=reverseAString(s,n+1);
	  s1=s1+s.charAt(n);
	  return s1;
  }
}
