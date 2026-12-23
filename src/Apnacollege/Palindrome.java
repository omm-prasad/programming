package Apnacollege;

public class Palindrome {
  public static void main(String[] args) {
	String s="madame";
	boolean b =isPalindrome(s,0,s.length()-1);
	System.out.println(b);
}
  public static boolean isPalindrome(String s,int i,int j) {
	   if(i==j || i>j) {
		   return true;
	   }
	   if(s.charAt(i)!=s.charAt(j)) {
		   return false;
	   }
	   return isPalindrome(s,i+1,j-1);
  }
}
