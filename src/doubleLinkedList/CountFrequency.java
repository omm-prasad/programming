package doubleLinkedList;

import java.util.HashMap;

public class CountFrequency {
 public static void main(String[] args) {
	int a[]= {1,2,3,2,1,2,3,4,4,5,5,6,6,6,7};
	HashMap<String,Integer> map=new HashMap<>();
	
	for(int i=0;i<a.length;i++) {
		if(map.containsKey(a[i]+"")) {
			 map.put(a[i]+"", map.get(a[i]+"")+1);
		}
		else {
			map.put(a[i]+"",1);
		}
	}
	System.out.println(map);
	
}
}
