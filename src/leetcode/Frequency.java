package leetcode;

import java.util.Arrays;
import java.util.HashMap;

public class Frequency {
  public static void main(String[] args) {
	String s="the day is sunny the the the sunny is is";
	String s1[]=s.split(" ");
	HashMap<String,Integer> map=new HashMap();
	for(int i=0;i<s1.length;i++) {
		if(map.containsKey(s1[i])) {
			int c= map.get(s1[i])+1;
			map.put(s1[i],c);
		}else {
		map.put(s1[i],1);
		}
	}
	System.out.println(map);
}
}
