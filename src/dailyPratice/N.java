package dailyPratice;

import java.util.HashMap;
import java.util.Map;

//frequency character
public class N {
  public static void main(String[] args) {
	  String s = "programming";
	  Map<Character, Integer> map=new HashMap<Character, Integer>();
	  
	  for(int i=0;i<s.length();i++) {
		  char ch=s.charAt(i);
		  if(!map.containsKey(ch)) {
			  map.put(ch, 1);
		  }else {
			  map.put(ch, map.get(ch)+1);
		  }
	  }
	  System.out.println(map);
}
}
