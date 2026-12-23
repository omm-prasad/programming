package SelfStudy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class p1 {
   public static void main(String[] args) {
	int a[]= {1,2,3,4,5,6,9,12};
	int k=1;
	int i=0;
	int j=a.length-1;
	while(i<j) {
		if(a[i]+1==a[i]+k) {
			i++;
			
		}else {
			
			int num=a[i]+k;
			System.out.print(num+" ");
			k++;
			
		}
	}
	

}
}
