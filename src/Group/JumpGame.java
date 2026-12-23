package Group;

import java.util.Scanner;

public class JumpGame {
  public static void main(String[] args) {
	  int a[] = {2,3,1,1,4};
	  System.out.println(jumpgame(a));
	
}
  public static boolean jumpgame(int a[]) {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter a number:");
	  int choose=sc.nextInt();
	  int value=a[choose];
	  if(value<a.length-1) {
	     if(a[value+1]==a[a.length-1]) {
		  return true;
	     }
	  }
	  return false;
  }
}
	  