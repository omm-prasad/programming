package dailyPratice;

import java.util.HashMap;
import java.util.Map;

public class Frequency {
 public static void main(String[] args) {
	int a[]= {1,2,3,1,2,3,9,4,5,6,6,7,8,9,8,9,7,6};
	Map<Integer, Integer> map=new HashMap<Integer, Integer>();
	
	for(int i=0;i<a.length;i++) {
		if(!map.containsKey(a[i])) {
			map.put(a[i],1);
		}
		else {
			map.put(a[i], map.get(a[i])+1);
		}
	}
	System.out.println(map);
}
}
