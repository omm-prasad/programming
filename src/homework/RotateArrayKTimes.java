package homework;

import java.util.Arrays;
import java.util.Scanner;

public class RotateArrayKTimes {
	public static void main(String[] args) {
		 int a[]= {1,2,3,4,5};
		
		  Scanner sc=new Scanner(System.in);
		  System.out.println("Enter a input");
		  int k=1;
		  int rotate=sc.nextInt();//i=1
		
		 while(k<=rotate) {
			 
			 int temp=a[a.length-1];
			 
			 for(int i=a.length-2;i>=0;i--) {//51234 45123  345123
				  a[i+1]=a[i];
			 }
			 
			a[0]=temp;
		    k++;
		 }	 
		  System.out.println(Arrays.toString(a));
	}
}
 

