package Group;

public class LargestPalindromeSubString {
   public static void main(String[] args) {
	   String s="abcabdrf";
	   System.out.println(largestSubString(s));
	
}
   public static String largestSubString(String s) {
	   String s1="";
	   String s2="";
	   
	   for(int i=0;i<s.length();i++) {
		   for(int j=i;j<s.length();j++) {
			   if(!s1.contains(""+s.charAt(j))) {
				   s1+=s.charAt(j);
//				   System.out.print(s.charAt(j));
			   }
			   else {
				   break;
			   }
		   }
		   if(s1.length()>s2.length()) {
			   s2="";
			   s2=s1;
			   s1="";
		   }
//		   System.out.println();
	   }
	   return s2;
	   
   }
}
