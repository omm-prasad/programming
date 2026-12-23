package Program;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HIi {
   public static void main(String[] args) {
	int a[]= {1,0,-1,0,-2,2};
	Arrays.sort(a);
	int target=0;
	ArrayList<Integer> list=new ArrayList();
	ArrayList<Integer> list1=new  ArrayList();
	ArrayList<Integer> list2=new ArrayList();
	ArrayList<List<Integer>> res=new ArrayList();
	
	for(int i=0;i<a.length;i++) {
		if(a[i]>0) {
			list.add(a[i]);
		}else if(a[i]<0) {
			list1.add(a[i]);
		}else {
			list2.add(a[i]);
		}
	}
	int sum=0;
	int sum1=0;
	if(list.size()==list1.size()) {
		for(int i=0;i<list.size();i++) {
			sum+=list.get(i);
			sum1+=list1.get(i);
		}
		if(sum-sum==0) {
			ArrayList<Integer> temp=new ArrayList();
			for(int i=0;i<list.size();i++) {
				temp.add(list.get(i));
				temp.add(list1.get(i));
			}
			res.add(temp);
		}
	}
	int index=0;
	
	if(list.size()==list2.size()) {
		for(int j=0;j<list.size();j++) {
		for(int i=0;i<list1.size();i++) {
			if(list.get(j)==-(list1.get(i))) {
				ArrayList<Integer> temp=new ArrayList();
				temp.add(list.get(j));
				temp.add(list1.get(i));
				temp.add(list2.get(index));
				index++;
				temp.add(list2.get(index));
				res.add(temp);
				index=0;
				
			}
		}
	}
	}
	System.out.println(res);
	
}
}
