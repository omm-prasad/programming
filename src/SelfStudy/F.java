
package SelfStudy;

import java.util.Arrays;

public class F {

   public static void main(String[] args) {
	 String s="abcader";
	 int ch[]=new int[26];
	 for(int i=0;i<s.length();i++) {
		 ch[s.charAt(i)-'a']++;
	 }
	 System.out.println(Arrays.toString(ch));
	 for(int i=0;i<ch.length;i++) {
		 if(ch[i]==1) {
			 System.out.println((char)(i+'a'));
			 return;
		 }
	 }
	 
}
}
