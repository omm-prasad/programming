package slidiingWindow;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class LongestSubStringWithoutRepeatingCharacater {
   public static void main(String[] args) {
	int a[]={3, 2, 4, 5, 6, 2, 7, 2, 2};
	int key=2;
	List<Integer> list=new ArrayList<Integer>();
	list=findOccurence(a,key,0);
	Collections.sort(list);
	System.out.println(list);
	
}
   public static List<Integer> findOccurence(int a[],int key,int n){
	   List<Integer> list1=new ArrayList<Integer>();
	   if(n==a.length-1) {
		   if(a[n]==key) {
			   list1.add(n);
			   return list1;
		   }
		   return list1;
	   }
	   list1=findOccurence(a,key,n+1);
	   if(a[n]==key) {
		   list1.add(n);
		   return list1;
	   }
	   return list1;
   }
}
