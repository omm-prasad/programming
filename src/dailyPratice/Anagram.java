package dailyPratice;

import java.util.HashMap;
import java.util.Map;

public class Anagram {
  public static void main(String[] args) {
	 String s="listen";
	 String s2="silent";
	 System.out.println(isAnagram(s,s2));
	 
}
  public static boolean isAnagram(String s,String s2) {
	  
	  if(s.length()!=s2.length()) {
		  return false;
		  
	  }
	  int ch[]=new int[26];
	  for(int i=0;i<s.length();i++) {
		  char ch1=s.charAt(i);
		  char ch2=s2.charAt(i);
		  ch[ch1-'a']++;
		  ch[ch2-'a']--;
	  }
	  for(int i=0;i<ch.length;i++) {
		  if(ch[i]!=0) {
			  return false;
		  }
	  }
	  return true;
  }
}
