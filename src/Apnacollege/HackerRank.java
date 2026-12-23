package Apnacollege;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class HackerRank {
 public static void main(String[] args) {
	List<Integer> list=new ArrayList();
	List<Integer>list1=new ArrayList();
	
	list.add(1);
	list.add(2);
	list.add(3);
	list.add(4);
	list.add(5);
	int sum=0;
	
	
	for(int i=0;i<list.size();i++) {
		for(int j=0;j<list.size();j++) {
			if(i==j) {
				continue;
			}
			else {
				sum+=list.get(j);
			}
		}
		list1.add(sum);
		sum=0;
	}
	Collections.sort(list1);
	System.out.println(list1);
	System.out.println("highest element sum is=>"+list1.get(list1.size()-1));
	System.out.println("Lowest element sum is =>"+list1.get(0));
	

	
}
 
 
}
