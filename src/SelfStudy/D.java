package SelfStudy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TreeSet;

public class D {
	public static TreeSet<Integer> m1(int a[],int i,int target,int j,TreeSet<Integer> set,int  count,int count1) {
		if(i==a.length && j<0) {
			return set;
		}
		if(a[i]==target && count==0) {
			set.add(i);
			count=count+1;
			
		}
		if(a[j]==target && count1==0) {
			set.add(j);
			count1+=1;
		}
		set=m1(a,i+1,target,j-1,set,count,count1);
		return set;
		
		
	 }
	 public static void main(String[] args) {
		TreeSet<Integer> set=new TreeSet<Integer>();
		int a[]= {5, 7, 7, 8, 8, 10};
		int j=a.length-1;
		int target=8;
		set=m1(a,0,target,j,set,0,0);
		System.out.println(set);
	
	}
}
