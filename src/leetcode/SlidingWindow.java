package leetcode;

import java.util.ArrayList;

public class SlidingWindow {
	public static void main(String[] args) {
     int n=5;
     int st=1;
     int matrix[][]=new int[n][n];
     for(int i=0;i<n;i++) {

         for(int j=0;j<n-i+1;j++) {
         	 System.out.print(" ");
         }
        for(int k=0;k<st;k++) {
        	  if(i==0||k==0) {
        		  matrix[i][k]=1;
        		  System.out.print(matrix[i][k]+" ");
        		  
        	  }
        	  else {
        		  matrix[i][k]=matrix[i-1][k-1]+matrix[i-1][k];
        		  System.out.print(matrix[i][k]+" ");
        	  }
        }
        st++;
        System.out.println();
            
     }
    
   	}

	
}
