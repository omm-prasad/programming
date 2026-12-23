package Program;

public class DiagonalSUm {
public static void main(String[] args) {
	int matrix[][]= {
			{1,2,3,4,5},
			{2,3,4,6,7},
			{3,4,5,6,7},
			{4,5,6,7,8},
			{5,6,7,8,9}
			
	};
	int sum=diagonalSum(matrix);
	System.out.println(sum);
}
public static int diagonalSum(int a[][]) {
	int row=0;
	int col1=a.length-1;
	int col2=0;
	int sum=0;
	while(row<=a.length-1 && col1>=0) {
		if(row>a.length/2) {
			sum=sum+a[row][col2]+a[row][col1];
			row++;
			col1++;
			col2--;
		
		}else {
			if(row==a.length/2) {
				sum=sum+a[row][col2];
			}else {
			sum=sum+a[row][col2]+a[row][col1];
			}
			row++;
			col1--;
			col2++;
			}
		
	}
	return sum;
	
	
	
}
}
