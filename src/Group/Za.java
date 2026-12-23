package Group;

import java.security.KeyStore.Entry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Za {
		public static void main(String[] args) {
			ArrayList<String> list1= new ArrayList(Arrays.asList("aman","omm","sip","abc","def","bapun","lipun","kunu"))	;
			HashMap<Integer,List<String>> map=new HashMap<>();
			for(int i=0;i<list1.size();i++) {
				int length=list1.get(i).length();
				String key=list1.get(i);
				if(!map.containsKey(length)) {
					map.put(length,new ArrayList(Arrays.asList(key)));
				}else {
					map.get(length).add(key);
				}
			}
			System.out.println(map);
		}
}
