package Group;

import java.util.ArrayList;

public class CombinationSum {
//	                                                             Input: candidates = [2,3,5], target = 8
//			                                                     Output: [[2,2,2,2],[2,3,3],[3,5]]
  public static void main(String[] args) {
	  ArrayList<ArrayList<Integer>> list=new ArrayList<>();
	
	  ArrayList<Integer> data=new ArrayList<>();
	  
	  int target=8;
	  int arr[]= {2,3,5};
	  
	  for(int i=0;i<arr.length;i++) {
		  ArrayList<Integer> list1=new ArrayList<>();
		  data.add(arr[i]);
		  
		  if(target%arr[i]==0) {
			   int iteration=target/arr[i];
			  for(int j=0;j<iteration;j++) {
				  list1.add(arr[i]);
			  }
			  list.add(list1);
		  }
		  else  {
			  int value=target%arr[i];
			  int division=target/arr[i];
//			  System.out.println("division"+division);
//			  System.out.println(value);
//			  
			  if(data.contains(division)) {
			       
			      for(int k=0;k<division;k++) {
			    	    list1.add(division);
			     }
			      list1.add(arr[i]);
			      list.add(list1);
			  }else {
				  
				   if(data.contains(value)) {
			         list1.add(value);
				     for(int k=0;k<division;k++) {
			    	     list1.add(arr[i]);
			     }
				     list.add(list1);
				   }

			      
			  }
	    }
		  
		  
		  
	  }
	  
	  
	  System.out.println(list);
	
}
}
