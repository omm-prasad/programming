package dailyPratice;

import java.util.HashSet;
import java.util.Set;

public class LongestSubString {
 public static void main(String[] args) {
	 String str = "aabcdefgh";
	 Set<Character> set=new HashSet<Character>();
	 
	 String s1="";
	 String s2="";
	 
	 for(int j=0;j<str.length();j++) {
		 
		 for(int i=j;i<str.length();i++) {
			 char ch=str.charAt(i);
			 if(set.add(ch)) {
				 s1+=ch;
			 }
			 
			 else if(s1.length()>s2.length()) {
					 s2=s1;
					 s1="";
					 set.clear();
					 set.add(ch);
					 s1+=ch;
			 }
			 else {
				 set.clear();
				 set.add(ch);
				 s1="";
				 s1+=ch;
			 }
				 
			
			
		 }
		 }
	 


	 if(s1.length()>s2.length()) {
		 s2=s1;
		 s1="";
	 }
	 System.out.println(s2);
}
}
