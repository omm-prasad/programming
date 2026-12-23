package SelfStudy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupByStringbasedTheirLength {
    public static void main(String[] args) {
	
    	List<String> list=Arrays.asList("Sipu","kunu","babaula","mikunu","nagana","lipun","bapun");
    	Map<Integer,ArrayList<String>> map=new HashMap();
    	for(int i=0;i<list.size();i++) {
    		int length=list.get(i).length();
    		String key=list.get(i);
    		if(!map.containsKey(length)) {
    			map.put(length,new ArrayList(Arrays.asList(key)));
    		}
    		
    		else {
    			map.get(length).add(key);
    		}
    		
    	}
    	System.out.println(map);
    	
    	
	}
}
