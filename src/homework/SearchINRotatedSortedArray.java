package homework;

import java.util.Arrays;
import java.util.Scanner;

public class SearchINRotatedSortedArray {
  public static void main(String[] args) {
	int a[]= {1,4,3,2,7,8,9};//1234789 2347891
	Arrays.sort(a);
	
	
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number:");
		int rotated=sc.nextInt();
		int k=1;
		while(k<=rotated) {
			int temp=a[0];
			System.out.println(temp);
			for(int i=1;i<a.length;i++) {
				a[i-1]=a[i];
				if(i==a.length-1) {
					a[i]=temp;
				}
			}
				k++;
	}
		System.out.println(Arrays.toString(a));
		System.out.print("Enter a element:");
		int target=sc.nextInt();
		for(int i=0;i<a.length;i++) {
			if(a[i]==target) {
				System.out.println("this element is present this index:"+i);
				break;
			}
		}

	
	
}
}
