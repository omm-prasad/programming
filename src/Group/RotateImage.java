package Group;

import java.util.Arrays;

public class RotateImage {
 public static void main(String[] args) {
	int matrix[][]= {{1,2,3},
			         {4,5,6},
		            	{7,8,9} 
			         };
	int matrix1[][]=new int[3][3];
	int count=0;
	for(int i=matrix.length-1;i>=0;i--) {
		
		for(int j=0;j<matrix.length;j++) {
			
			matrix1[count][j]=matrix[i][j];
//			System.out.print(matrix1[count][j]);
			
		}
//		System.out.println();
		count++;
		
	}
	System.out.println(Arrays.deepToString(matrix1));
}
}
