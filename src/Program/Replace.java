package Program;

import java.util.Arrays;

public class Replace {
	public static void main(String[] args) {
        
	int [] n= {1,4,6,7,8,9,4,5,6,7,2,3,4,5,67};
		
		int a[]=new int[68];
		for(int i=0;i<n.length;i++) {
			a[n[i]]++;
			
		}
		for(int i=0;i<a.length;i++) {
			if(a[i]==0) {
				continue;
			}
			else {
				System.out.println(i + " -> " + a[i]);
			}
		}
		
	}

}
