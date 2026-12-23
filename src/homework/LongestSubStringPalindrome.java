package homework;

public class LongestSubStringPalindrome {
  public static void main(String[] args) {
	  String str="madamwetfg";
	  String longest="";
	  String large="";
	  
	  for(int i=0;i<str.length();i++) {
		  int st=i;
		  int end=str.length()-1;
		  while(st<end) {
			  if(str.charAt(st)==str.charAt(end)) {
				  st++;
				  end--;
				  longest+=str.charAt(st);
			  }
			  longest="";
			  st++;
			  end--;
		  }
		  if(large.length()<longest.length()) {
			  large+=longest;
			  longest="";
		  }
	  }
	  System.out.println("Longest palindrome substring is="+large);
  }
}