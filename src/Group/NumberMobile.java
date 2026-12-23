package Group;

import java.util.ArrayList;
import java.util.Scanner;

public class NumberMobile {
  public static void main(String[] args) {
	String s[]= {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
	Scanner sc=new Scanner(System.in);
	ArrayList<String> list=new ArrayList<>();
	
	System.out.println("Enter the 1st  number ");
	int num1=sc.nextInt();
	
	System.out.println("Enter the second number");
	int num2=sc.nextInt();
    
	for(int i=0;i<s[num1].length();i++) {
		if(num1!=num2) {
		for(int j=0;j<s[num2].length();j++) {
			
			String s1=""+s[num1].charAt(i)+s[num2].charAt(j);
			list.add(s1);
			s1=null;
		}
		}
		else {
			String s2=""+s[num1].charAt(i);
			list.add(s2);
		}
		
	}
	System.out.println(list);
	
	
	}
}

