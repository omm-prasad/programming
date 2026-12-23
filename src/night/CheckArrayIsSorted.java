package night;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class CheckArrayIsSorted {
   public static void main(String[] args) {
	 
	   int a[]= {1,2,3,4,5,2,1,3,4,5};
	   List<Integer> list=new ArrayList<Integer>();
	   int sum=0;
	   
	   int k=3;
	  
	   for(int i=0;i<k;i++) {
		   sum+=a[i];
		   list.add(a[i]);
	   }
	   System.out.println(sum);
	   int windowSum=0;
	   for(int i=k;i<a.length;i++) {
		   windowSum=sum-a[i-k]+a[i];
		   System.out.println(windowSum);
		   if(windowSum>sum) {
			   sum=windowSum;
			   list.clear();
			   list.add(a[i-2]);
			   list.add(a[i-1]);
			   list.add(a[i]);
			  
		   }
		   windowSum=0;
	   }
	   System.out.println(list);
	 
   }
}
