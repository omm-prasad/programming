package night;

import java.util.Arrays;

public class SpiralMatrix {
	public static void main(String[] args) {
		int matrix[][] = new int[5][5];
		int value=1;
		int strow=0;
		int endrow=matrix.length-1;
		int stcol=0;
		int endcol=matrix.length-1;
		
		while(strow<=endrow && stcol<=endcol) {
			for(int i=stcol;i<=endcol;i++) {
				matrix[strow][i]=value++;
			}
			for(int i=strow+1;i<=endrow;i++) {
				matrix[i][endcol]=value++;
			}
			for(int i=endcol-1;i>=stcol;i--) {
				if(stcol==endcol) {
					break;
				}
				matrix[endrow][i]=value++;
				
			}
			for(int i=endrow-1;i>strow;i--) {
				if(strow==endrow) {
					break;
				}
				matrix[i][stcol]=value++;
			}
			stcol++;
			endcol--;
			strow++;
			endrow--;
			
		}
		for(int i=0;i<matrix.length;i++) {
			for(int j=0;j<matrix[i].length;j++) {
				System.out.print(matrix[i][j]+"\t");
			}
			System.out.println();
		}
	}		
}
			
		  
			   
		
		 
		   
	
	