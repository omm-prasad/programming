package Apnacollege;

public class ReverseAString {
   public static void main(String[] args) {
	 String s="barish";
	 
	 String s1= reverse(s,0);
	 System.out.println(s1);
	 
}
   public static String reverse(String s,int length) {
	   String s1="";
	   if(length==s.length()-1) {
		   return s1+s.charAt(length);
	   }
	   s1=reverse(s,length+1);
	   return s1+s.charAt(length);
   }
}
