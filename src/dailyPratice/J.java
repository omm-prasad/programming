package dailyPratice;

//Anagram
public class J {
  public static void main(String[] args) {
	String s="listen";
	String s1="silent";
	System.out.println(m1(s,s1));
	
}
  public static boolean m1(String s,String s1) {
	  if(s.length()!=s1.length()) {
		  return false;
	  }
	  int ch[]=new int[26];
	  for(int i=0;i<s.length();i++) {
		  char ch1=s.charAt(i);
		  char ch2=s1.charAt(i);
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
