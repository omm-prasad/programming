package backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindAllCombinationThatSum {
  public static void main(String[] args) {
	List<List<Integer>> list=new ArrayList<List<Integer>>();
    List<Integer> list1=Arrays.asList(2,3,5,7);
	int target=7;
	list=findAllCombination(list1,target,0);
	
}
  public static List<List<Integer>> findAllCombination(List<Integer> list,int target,int n){
	  List<List<Integer>> list1=new ArrayList<List<Integer>>();
	  int value=0;
	  if(n==list.size()-1) {
		 value=list.get(n);
		 if(list.contains(target-value)) {
			 list.indexOf(target-value);
			 list.add(list.get(n));
			 list.add(list.get(list.indexOf(target-value)));
		 }
		 else {
			 
		 }
		 
		
	  }
  }
}
