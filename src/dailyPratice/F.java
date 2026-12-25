package dailyPratice;

import java.util.Arrays;

//move all zeroes to the end
public class F {
  public static void main(String[] args) {
	  int[] a = {0, 10, 0, 20, 30, 0, 40};
	  int index=0;
	  
	  for(int i=0;i<a.length;i++) {
		  
		  
		  if(a[i]!=0 ) {
			  int temp=a[i];
			  a[i]=a[index];
			  a[index]=temp;
			  index++;
		  }
	  }
	  System.out.println(Arrays.toString(a));
}
}
