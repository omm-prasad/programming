package marathali;

import java.util.ArrayList;
import java.util.List;

public class TwoPointer {
   public static void main(String[] args) {
	int a[]= {1,2,3,4,5,6,7};
	int target=5;
	List<Integer> list=new ArrayList();
	int i=0;
	int j=a.length-1;
	list=recurs(a,0,a.length-1,target);
	System.out.println(list);
	
}
   public static List<Integer> recurs(int a[],int i,int j,int target){
	   int sum=a[i]+a[j];
	   List<Integer> list=new ArrayList();
	   if(sum==target) {
		   list.add(i);
		   list.add(j);
		   return list;
	   }
	   if(sum<target&&i<a.length-1) {
		  list= recurs(a,i+1,j,target);
	   }else if(sum>target && j>0) {
		  list= recurs(a,i,j-1,target);
	   }
	   return list;
   }
}
