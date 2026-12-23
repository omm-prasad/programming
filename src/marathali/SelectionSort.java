package marathali;

import java.util.Arrays;

public class SelectionSort {
  public static void main(String[]args) {
	  int a[]= {5,4,3,2,1};
	  selectionSort(a);
	  System.out.println(Arrays.toString(a));
  }
  public static void selectionSort(int a[]) {
	  for(int i=0;i<a.length-1;i++) {
		  int small=i;
		  for(int j=i+1;j<a.length;j++) {
			  if(a[small]>a[j]) {
				  small=j;
			  }
		  }
		  int x=a[small];
		  a[small]=a[i];//a[j]=5
		  a[i]=x;//a[0]=1
	  }
  }
}
