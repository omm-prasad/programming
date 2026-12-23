package Group;

import java.util.Scanner;

public class MultiplyString {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the 1st number:");
	String s=sc.nextLine();
	System.out.println("Enter the second number:");
	String s1=sc.nextLine();
	
	int num1=Integer.parseInt(s);
	int num2=Integer.parseInt(s1);
	
	int multiply=num1*num2;
	System.out.println("Final result is :"+multiply);
			
}
}
