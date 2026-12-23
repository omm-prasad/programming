package Program;

import java.util.Arrays;

public class Anagram2 {
 public static void main(String[] args) {
	String s="hello";
	String s2="hello";
	
	char ch[]=s.toCharArray();
	char ch1[]=s.toCharArray();
	Arrays.sort(ch);
	Arrays.sort(ch1);
	if(Arrays.equals(ch,ch1)) {
		System.out.println("it is Anagram");
	}else {
		System.out.println("it is not Anagram");
	}
}
}
