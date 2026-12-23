package SelfStudy;

import java.util.Arrays;

public class ShifetdZero {
  public static void main(String[] args) {
	int a[]= {0,1,0,3,1,2};
	
	for(int i=0;i<a.length;i++) {
		for(int j=i;j<a.length-1;j++) {
			if(a[j]==0) {
				int temp=a[j+1];
				
				a[j+1]=a[j];
				a[j]=temp;
				
			}
		}
	}
	System.out.println(Arrays.toString(a));
}
}
