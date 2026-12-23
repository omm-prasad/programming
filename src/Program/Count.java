package Program;

import java.util.HashMap;
import java.util.Map;

public class Count {
  public static void main(String[] args) {
	char ch[]= {'a','r','d','a','r','u','o','r'};
	Map<Character,Integer> map=new HashMap();
	
	for(int i=0;i<ch.length;i++) {
		if(map.get(ch[i])==null) {
			map.put(ch[i], 1);
		}else {
			int c=map.get(ch[i]);
			
			map.put(ch[i], c+1);
		}
	}
	System.out.print(map);
}
}
