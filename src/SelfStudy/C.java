package SelfStudy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class C {
	
	public static Set<Integer> printNumber(int a[],int index,Set<Integer> set,int data) {
        
        
		if(a.length==index) {
			return set;
		}
		if(data==a[index]) {
			set.add(a[index]);
			return set;
		}
		set=printNumber(a,index+1,set,data);
		data=a[index];
		
		set=printNumber(a,index+1,set,data);
		return set;
		
		
	}
  public static void main(String[] args) {
	  int a[]= {2,3,2,3,1};
	  Set<Integer> list=new HashSet();
	  int index=0;
	  System.out.println(printNumber(a,index,list,-1));;
	  
}
}
