package Group;

import java.util.ArrayList;

public class MaximumProftFRomStockPrice {
  public static void main(String[] args) {
	 int a[]= {15,1,60,7,8,5,3};
	 ArrayList<Integer> list=new ArrayList();
	 int day1=-1;
	 int day2=-1;
	 int profit=0;
	 int res=0;
	 
	 for(int i=0;i<a.length-1;i++) {
		 for(int j=i+1;j<a.length;j++) {
			 
			 if(a[i]<a[j]) {
				 res=a[j]-a[i];
			 }
			 
			 
			if(profit<res) {
				profit=res;
				day1=i;
				day2=j;
			}
		 }
		 
		 
	 }
	 list.add(day1);
	 list.add(day2);
	 System.out.println(list);
	 
}
}
