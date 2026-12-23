package homework;

import java.util.Arrays;

public class ShiftedAllZeroesToEnd {
  public static void main(String[] args) {
	int a[]= {1,0,23,0,0,0,1,4,5,6,9};
	int b[]=new int[a.length];
	int index=0;
	
	for(int i=0;i<a.length;i++) {
		if(a[i]!=0) {
			b[index]=a[i];
			index++;
		}
	}
	
	System.out.println(Arrays.toString(b));
}
}
