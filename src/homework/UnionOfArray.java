package homework;

import java.util.ArrayList;

public class UnionOfArray {
public static void main(String[] args) {
	int a[]= {1,2,3};
	int b[]= {2,3,4,5,6,7};
	ArrayList<Integer> arr=new ArrayList<>();
	
    for(int i=0;i<a.length;i++) {
    	   if(!arr.contains(a[i])) {
    		   arr.add(a[i]);
    	   }
    }
    for(int i=0;i<b.length;i++) {
 	   if(!arr.contains(b[i])) {
 		   arr.add(b[i]);
 	   }
 }
    System.out.println(arr);
}
}
