package Program;

import java.util.Arrays;

public class MissingNumber {
public static void main(String[] args) {
	int a[]= {10,20,12};
	Arrays.sort(a);
	
	int num1=a[0];
     int num2=a[a.length-1];
    
    int arr[]=new int[num2];

for(int i=num1;i<a.length;i++) {
		arr[a[i]]++;
}
	for(int i=num1;i<arr.length;i++) {
		if(arr[i]==0) {
		System.out.print(i+" ");
		}
		
	}
}
}
