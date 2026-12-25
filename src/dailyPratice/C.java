package dailyPratice;

import java.util.Arrays;

//reverse array
public class C {
  public static void main(String[] args) {
	  int[] a = {10, 20, 30, 40, 50};
	  int i=0;
	  int j=a.length-1;
	  
	  while(i<j) {
		  
		  int temp=a[j];
		 a[j]=a[i];
		 a[i]=temp;
		 i++;
		 j--;
	  }
	  System.out.println(Arrays.toString(a));
}
}
