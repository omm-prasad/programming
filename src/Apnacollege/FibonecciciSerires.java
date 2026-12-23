package Apnacollege;

import java.util.ArrayList;
import java.util.List;

public class FibonecciciSerires {
  public static void main(String[] args) {
	List<Integer> list=new ArrayList();
	int n=10;
	list=fibonecci(n);
	System.out.println(list);
}
  public static List<Integer> fibonecci(int n){
	  int sum=0;
	  List<Integer> list=new ArrayList();
	  if(n==0||n==1) {
		  sum=sum+n;
		  list.add(0);
		  list.add(1);
		  return list;
	  }
	  list=fibonecci(n-1);
	  sum=list.get(n-1)+list.get(n-2);
	  list.add(sum);
	  return list;
  }
}
