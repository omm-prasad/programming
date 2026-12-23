package backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CheckPratice {
   public static void main(String[] args) {
	List<List<Integer>> list1=new ArrayList<List<Integer>>();
	List<Integer> list=Arrays.asList(2,3,-4);
    
	int target=1;
	for(int i=0;i<list.size();i++) {
		int sum=0;
		if(target==list.get(i)){
		    List<Integer> temp = new ArrayList<>();
			temp.add(list.get(i));
			list1.add(temp);
			System.out.println("used 1")	;
			}
		if(list.contains(target-list.get(i))) {
			 List<Integer> temp = new ArrayList<>();
			temp.add(list.get(i));
			temp.add(list.get(list.indexOf(target-list.get(i))));
			list1.add(temp);
			System.out.println("used 2")	;
			
		}
		if(target%list.get(i)==0) {
			List<Integer> temp = new ArrayList<>();
			int count=target/list.get(i);
			for(int r=1;r<=count;r++) {
				temp.add(list.get(i));
			}
			list1.add(temp);
			System.out.println("used 3")	;
		}
		for(int j=0;j<list.size();j++) {
			
			sum=list.get(i)+list.get(j);
			if(list.contains(target-sum)) {
			   List<Integer> temp = new ArrayList<>();
			   temp.add(list.get(i));
			   temp.add(list.get(j));
			   temp.add(list.get(list.indexOf(target-sum)));
			   list1.add(temp);
			   System.out.println("used 4")	;
			}
		}
	}
	System.out.println(list1);
	
}
}
