package Apnacollege;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class B{
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the length:");
		int size=sc.nextInt();
		
		System.out.println("ENter the number:");
		int n=sc.nextInt();
		
		ArrayList<Integer> list=new ArrayList();
		
		int j=1;
		
		while(j<=15) {
			if(size%2!=0) {
				
			for(int i=1;i<=size;i++) {
				list.add(n);
				System.out.print(n+" ");
				n=n+1;
				
			}
			
		}
			else {
				break;
			}
			
			int num=list.get(list.size()/2);
			n=num;
			num=0;
			
			list.clear();
			System.out.println();
			j++;
			
			
		}
	}
}
  
 
