package dailyPratice;

import java.util.HashSet;
import java.util.Set;

//first repeating character
public class L {
 public static void main(String[] args) {
	String s="abcbad";
	System.out.println(m1(s));
}
 public static Character m1(String s) {
	 
	 Set<Character> set=new HashSet<Character>();
	 for(int i=0;i<s.length();i++) {
		 char ch=s.charAt(i);
		 if(!set.add(ch)) {
			 return ch;
		 }
	 }
	 return ' ';
 }
}
