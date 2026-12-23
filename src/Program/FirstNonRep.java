package Program;

import java.util.HashMap;

public class FirstNonRep {
  public static void main(String[] args) {
	String s="aabccd";
	
	char ch[]=s.toCharArray();
	HashMap<Character,Integer> map=new HashMap();
	
	for(int i=0;i<ch.length;i++) {
		if(map.containsKey(ch[i])){
			map.put(ch[i],map.get(ch[i])+1);
		}else {
			map.put(ch[i],1);
		}
}
	for(int i=0;i<ch.length;i++) {
		
		if(map.get(ch[i])==1) {
			System.out.println("first non repeating charaxter"+"==> "+ch[i]);
		}
		
		
		
	}
	}
}
