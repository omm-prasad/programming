package Group;

import java.util.Arrays;

public class ReverseACharacter {
  public static void main(String[] args) {
	String s[]= {"sipu","babu","suna","kunu","baby"};
	String s1[]=new String[s.length];
	for(int i=0;i<s.length;i++) {
		String s2="";
		for(int j=s[i].length()-1;j>=0;j--) {
			s2+=s[i].charAt(j);
		}
		s1[i]=s2;
	}
	System.out.println(Arrays.toString(s));
	System.out.println(Arrays.toString(s1));
}
}
