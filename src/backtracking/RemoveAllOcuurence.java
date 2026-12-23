package backtracking;

import java.util.ArrayList;
import java.util.List;

public class RemoveAllOcuurence {
  public static void main(String[] args) {
	List<Integer> list=new ArrayList();
	int a[]= {1,2,3,4,5,2,4,4,2};
	int target=2;
	list=isOccurence(a,target,a.length-1);
	System.out.println(list);
	
}
  public static List<Integer> isOccurence(int a[],int target,int n){
	  List<Integer> list=new ArrayList();
	    if(n==0) {
		   if(a[n]!=target) {
		     list.add(a[n]);
		     return list;
	       }
		    return list;
	    }
	    list=isOccurence(a,target,n-1);
	    if(a[n]!=target) {
	    	   list.add(a[n]);
	    	   return list;
	    	 }
	    return list;
	  
  }
}
