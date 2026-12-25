package dailyPratice;

import java.util.Arrays;

public class MoveAllZerosToEnd {
  public static void main(String[] args) {
	int a[]= {0, 1, 0, 3, 12, 0, 5};
	
	int index=0;
	
	for(int i=0;i<a.length;i++) {
		
		
		if(a[i]!=0) {
			 int temp=a[index];
			 a[index]=a[i];
			 a[i]=temp;
			 index++;
		}
	}
	System.out.println(Arrays.toString(a));
}
}
