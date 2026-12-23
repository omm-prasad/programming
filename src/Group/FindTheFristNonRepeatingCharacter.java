package Group;

import java.util.HashMap;
import java.util.Map;

public class FindTheFristNonRepeatingCharacter {
  public static void main(String[] args) {
	String s="abcdabcedjk";
	
	char ch[]=s.toCharArray();
	Map<Character,Integer> map=new HashMap();
	for(int i=0;i<ch.length;i++) {
	
		if(map.containsKey(ch[i])) {
			map.put(ch[i],map.get(ch[i])+1);
			
		}else {
			map.put(ch[i],1);
		}
	}
	System.out.println(map);
	for(int i=0;i<ch.length;i++) {
		if(map.get(ch[i])==1) {
			System.out.println("first non repeating character is :"+ch[i]);
			break;
		}
	}
}
}
