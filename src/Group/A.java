package Group;

import java.util.ArrayList;
import java.util.Arrays;

public class A {
  public static void main(String[] args) {
	int a[]= {2, 3, 4, 7, 8, 10, 15};
	int i=0;
	int start=0;
	
	while(i<a.length) {
		if(a[i]==a[0]+start) {
			start++;
			i++;
			
		}else {
			System.out.println("missing number is=>"+( a[0]+start));
			start++;
		}
		
	}
	
  }
  
}
