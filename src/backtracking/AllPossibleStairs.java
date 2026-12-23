package backtracking;

import java.util.ArrayList;
import java.util.List;

public class AllPossibleStairs {
  public static void main(String[] args) {
	List<List<Integer>> list1=new ArrayList<List<Integer>>();
	int n=4;
    list1=possibleStair(n);
	
}
  public static List<List<Integer>> possibleStair(int n){
	  List<List<Integer>> list1=new ArrayList<List<Integer>>();
	  List<Integer> temp=new ArrayList();
	  if(n==0) {
		 
		  return list1;
	  }
	  possibleStair(n-1);
	  temp.add(n);
	  possibleStair(n-2);
	  
	  
  }
}
