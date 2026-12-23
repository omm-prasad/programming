package night;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StoreTheElementsInBasedOnTheNumber {
     public static void main(String[] args) {
    	   List<String> list=new ArrayList(Arrays.asList("babula","mikunu","kunu","sipu"));
    	   Map<Integer,List<String>> map=new HashMap<Integer, List<String>>();
    	   
    	   for(int i=0;i<list.size();i++) {
    		   int length=list.get(i).length();
    		   if(!map.containsKey(length)) {
    			   map.put(length,new ArrayList(Arrays.asList(list.get(i))));
    		   }else {
    			   map.get(length).add(list.get(i));
    		   }
    	   }
    	   System.out.println(map);
	}
}
