package leetcode;

import java.util.Arrays;

public class AddTwoSortedArrays {
public static void main(String[] args) {
	int a[]= {2,2,4,4};
	int b[]= {2,2,2,4,4};
	int c[]=new int[a.length+b.length];
	
	
	
	int i=0; int j=0; int k=0;
	
	while(i<a.length && j<b.length) {
		
		if(a[i]<b[j]) {
			c[k]=a[i];
			i++;
			k++;
		}
		else if(a[i]==b[j]) {
			c[k]=a[i];
			i++;
			k++;
		}
		else {
			c[k]=b[j];
			k++;
			j++;
		}
	}
	while(i<a.length) {
		c[k]=a[i];
		i++;
		k++;
	}
	while(j<b.length) {
		c[k]=b[j];
		j++;
		k++;
	}
	float median=(float) ((c[0]+c[c.length-1])/2.0);
	
	System.out.println(median);
	
	System.out.println(Arrays.toString(c));
	
}
}
