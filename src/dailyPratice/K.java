package dailyPratice;

import java.util.HashMap;
import java.util.Map;

//first non repeating character
public class K {
  public static void main(String[] args) {
	  String s = "aabbcdeff";
	  System.out.println(m1(s));
  }
  public static Character m1(String s) {
	  Map<Character, Integer> map=new HashMap<Character, Integer>();
	  for(int i=0;i<s.length();i++) {
		  char ch=s.charAt(i);
		  if(!map.containsKey(ch)) {
			  map.put(ch, 1);
		  }else {
			  map.put(ch, map.get(ch)+1);
		  }
	  }
	  for(int i=0;i<s.length();i++) {
		  char ch=s.charAt(i);
		  if(map.get(ch)==1) {
			  return ch;
		  }
	  }
	  return ' ';
}
  
}
