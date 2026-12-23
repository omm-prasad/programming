package marathali;

public class MatrixProblem {
 public static void main (String[]args) {
	 int a[][]= {{1,2,1},
			 {2,2,3},
			 {3,2,1}};
	 
	 int [][]b= {{2,2,1},
			 {1,1,4},
			 {3,2,5}};
	 
 int [][]c=new int[3][3];
 for(int i=0;i<a.length;i++) {
	 int sum=0;
	 for(int j=0;j<a[i].length;j++) {
		 for(int k=0;k<a[i].length;k++) {
			 sum=sum+a[i][k]*b[k][j];
			 c[i][j]=sum;
		 }
	 
	 }
}
 for(int i=0;i<c.length;i++) {
	 for(int j=0;j<c[i].length;j++) {
		 System.out.print(c[i][j]+" ");
	 }
	 System.out.println();
 }
 }
}
 

