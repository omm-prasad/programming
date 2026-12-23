package marathali;

public class PascalTriangle {
  public static void main(String[]args) {
	  int n=6;
	  int a[][]=new int[n][];
	 m1(a);	  
	  for(int k=0;k<a.length;k++) {
	  for(int l=0;l<a[k].length;l++) {
	  System.out.print(a[k][l]);
	  }
	  System.out.println();
	  }
  }
  public static void m1(int [][]a) {
	   for(int i=0;i<a.length;i++) {
		   a[i]=new int[i+1];
		   for(int j=0;j<a[i].length;j++) {
			   if(i==j||j==0) {
				   a[i][j]=1;
			   }
			   else {
				   a[i][j]=a[i-1][j-1]+a[i-1][j];
			   }
				
				   
		   }
	   }
  }
}
