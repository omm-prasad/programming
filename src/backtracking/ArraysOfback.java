package backtracking;

import java.util.Arrays;

public class ArraysOfback {
  public static void changeArray(int a[],int i,int value) {
	  
	  if(i==a.length) {
		  printArray(a);
		  return;
	  }
	  
	  a[i]=value;
	  changeArray(a,i+1,value+1);
	  a[i]=a[i]-2;
  }
  public static void printArray(int a[]) {
	  System.out.println(Arrays.toString(a));
  }
 
  public static void main(String[] args) {
	int a[]=new int[5];
	changeArray(a,0,1);
	printArray(a);
	
}
}
