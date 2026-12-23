package SelfStudy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Frequency {
  public static void main(String[] args) {
	ArrayList<Integer> list=new ArrayList(Arrays.asList(1,2,3,4,3,3,2,1,2,4));
	Map<Integer,Integer>map=new HashMap();
	
	for(int i=0;i<list.size();i++) {
		int key=list.get(i);
		if(!map.containsKey(key)) {
			map.put(key, 1);
		}else {
		  map.put(map.get(key), map.get(key)+1);
		}
	}
	System.out.println(map);
}
}
