package Program;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class CountTheFrequencyOfCharacter {
   public static void main(String[] args) {
	String s1="sipu";
	String s2="sipuuuu";
	if(s1.length()!=s2.length()) {
		System.out.println("it is not anagram");
		return;
	}
    char ch[]=new char[26];
    char ch2[]=new char[26];
    int index=0;
    for(int i=0;i<s1.length();i++) {
    	   ch[index]=s1.charAt(i);
    	   ch2[index]=s2.charAt(i);
    	   index++;
    	
    }
    for(int i=0;i<ch.length;i++) {
    	   
    	if(ch[i]!=ch2[i]) {
    		System.out.println("it is not anagram");
    		return ;
    	}
    }
    System.out.println("it is anagram");
    
	
		
}
}
