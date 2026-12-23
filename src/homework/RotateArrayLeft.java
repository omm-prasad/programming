package homework;

import java.util.Arrays;
import java.util.Scanner;

public class RotateArrayLeft {
  public static void main(String[] args) {
	int a[]= {1,2,3,4,5};
	System.out.println("ENter a input");//23451 //34512
	Scanner sc=new Scanner(System.in);
	int k=1;
	int rotate=sc.nextInt();
	while(k<=rotate) {
		int temp=a[0];
		for(int i=1;i<a.length;i++) {
			a[i-1]=a[i];
			if(i==a.length-1) {
				a[i]=temp;
			}
		}
		k++;
		
	}
	System.out.println(Arrays.toString(a));
}
}
