package Group;

import java.util.ArrayList;

public class Filter {
  public static void main(String[] args) {
	int a[]= {10,23,40,45,34};
//	ArrayList<Integer> list=new ArrayList<>();
	System.out.println(newarr(a));
	
}
  public static ArrayList<Integer> newarr(int a[]) {
	  ArrayList<Integer> list=new ArrayList<>();
	  for(int i=0;i<a.length;i++) {
		  if(a[i]>30) {
			  list.add(a[i]);
		  }
	  }
	  return list;
  }
}
