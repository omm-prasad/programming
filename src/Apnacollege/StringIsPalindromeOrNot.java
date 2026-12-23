package Apnacollege;

public class StringIsPalindromeOrNot {
   public static void main(String[] args) {
	String s="maddam";
	boolean res=isPalindrome(s,0,s.length()-1);
	System.out.println(res);
}
   public static Boolean isPalindrome(String s,int i,int j) {
	   
	   if(i==j ||i>j) {
		   return true;
	   }
	     isPalindrome(s,i+1,j-1);
	     return s.charAt(i)==s.charAt(j);
   }
} 
