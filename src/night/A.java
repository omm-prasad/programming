package night;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
public class A {
	
	   public static void main(String[] args) {
		int a[]= {0,1,0,3,2};
		int index=0;
		for(int i=0;i<a.length-1;i++) {
			if(a[i]!=0) {
				index=index+1;
			}
			if(a[i]==0 && a[i+1]!=0 ) {
				int temp=a[i+1];
				a[i+1]=a[i];
				a[index]=temp;
				index++;
			}
		}
		System.out.println(Arrays.toString(a));
	}
 }


