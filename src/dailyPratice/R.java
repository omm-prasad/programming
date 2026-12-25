package dailyPratice;

import java.util.HashMap;
import java.util.Map;

//frequency of duplicates an element
public class R {
  public static void main(String[] args) {
	  int[] a = {10, 20, 10, 30, 20, 10, 40};
	  Map<Integer, Integer> map=new HashMap<Integer, Integer>();
	  
	  for(int i=0;i<a.length;i++) {
		  if(!map.containsKey(a[i])) {
			  map.put(a[i], 1);
		  }
		  else {
			  map.put(a[i], map.get(a[i])+1);
		  }
	  }
	  System.out.println(map);
}
}
