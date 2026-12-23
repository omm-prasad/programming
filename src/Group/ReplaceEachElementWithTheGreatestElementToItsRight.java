package Group;

import java.util.Arrays;

public class ReplaceEachElementWithTheGreatestElementToItsRight {
 public static void main(String[] args) {
	
	int a[]= {17, 18, 5, 4, 6, 1};
	int max=0;
	for(int i=a.length-1;i>0;i--) {
		if(a[i]<a[i-1]) {
			a[i]=a[i-1];
		}
	}
	
	 System.out.println(Arrays.toString(a));
}
}
