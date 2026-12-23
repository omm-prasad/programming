package marathali;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RemoveDuplicateUsingRecursion {
   public static void main(String[] args) {
	 int a[]= {1,2,3,1,2,3,2,1,3,4,5,6,7,5,4,3};
	 List<Integer> list=new ArrayList();
	list= removeDuplicate(a,0);
	Collections.sort(list);
	System.out.println(list);
}
   public static List<Integer> removeDuplicate(int a[],int i) {
	   List<Integer> list=new ArrayList();
	   if(i==a.length-1) {
		   list.add(a[i]);
		   return list;
	   }
	    list= removeDuplicate(a,i+1);
	    if(!list.contains(a[i])) {
	    	list.add(a[i]);
	    }
	   return list;
   }
}
