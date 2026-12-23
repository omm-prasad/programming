package Program;

import java.util.HashMap;

public class FindChara {
  public static void main(String[] args) {
	  String s="bala";
	  
	  HashMap<Character,Integer> map=new HashMap();
	  char ch[]=s.toCharArray();
	  for(int i=0;i<ch.length;i++) {
		  if(map.containsKey(ch[i])) {
			  map.put(ch[i], map.get(ch[i])+1);
		  }else {
			  map.put(ch[i],1);
		  }
	  }
	  System.out.println(map);
	  
}
}
