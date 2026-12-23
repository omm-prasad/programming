package SelfStudy;

import java.util.Arrays;

public class Rotate {
  public static void main(String[] args) {
	int a[] = {1,2,3,4,5,6,7};
	
	int i=0;
	int j=a.length-1;
	int k=3;
	int st=1;
	while(st<=3) {
		int temp=a[i];
		a[i]=a[j];
		a[j]=temp;
		i++;
		j--;
		st++;
	}
	//189
	System.out.println(Arrays.toString(a));
	
}
}
