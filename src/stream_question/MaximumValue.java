package stream_question;

import java.util.Arrays;

public class MaximumValue {
    public static void main(String[] args) {
		int a[]= {10,20,30,30,40,10,10};
		int n=40;
		int b[]=new int[n+1];
		int count=0;
		
		int index=0;
		for(int i=0;i<a.length;i++) {
			b[a[i]]++;
		}
		for(int i=0;i<b.length;i++) {
			if(b[i]>1) {
				count++;
		   }
			if(b[i]>2) {
				
			}
		}
		System.out.println(count);
		int c[]=new int[a.length-count];
		System.out.println(c.length);
	   for(int i=0;i<b.length;i++) {
		   if(b[i]>=1) {
			   c[index]=i;
			   index++;
		   }
	}
	   
		   System.out.println(Arrays.toString(c));
	  
    }
}

