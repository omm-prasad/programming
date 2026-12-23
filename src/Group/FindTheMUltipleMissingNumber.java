package Group;

import java.util.ArrayList;
import java.util.Arrays;

public class FindTheMUltipleMissingNumber {
   public static void main(String[] args) {
	int a[]= {1,4,5,6,7,10};
	ArrayList<Integer> list=new ArrayList();
   int i=0; int j=a.length-1; int num=0; int count=0;
	Arrays.sort(a);
	int max=a[a.length-1];
	int min=a[0];
	
	while(i<=a.length-1)	{
		if(min==a[i]) {
			i++;
			min++;
		}
		else {
			list.add(min);
			min++;
		}
	}
	System.out.println(list);
	
}
}
