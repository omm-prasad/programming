package Apnacollege;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class SubPArt {
	public static void main(String[] args) {
		int fact1=1;
		int num=9;
		System.out.println(fact3(num,fact1));
		
	}
	public static int fact3(int n,int fact) {
		
		if(n==1) {
			return fact;
		}
		fact=fact*n;
		
		return fact3(n-1,fact);
        
	}
}
