package Program;

public class SearchInSortedMatrix {
  public static void main(String[] args) {
	int matrix[][]= {
			
			{10,12,15,17},
			{11,14,17,19},
			{12,15,19,29},
			{13,32,35,37}
	};
	int key=37;
	stairMatrix(matrix,key);
}
  public static boolean stairMatrix(int a[][],int key) {
	  int row=a.length-1; int col=0;
	  System.out.println(a[row][col]);
	  while(row>=0 && col<=a.length-1 ){
	  if(key==a[row][col]) {
		  System.out.println("key is found and present inside => "+"a"+"["+row+","+col+"]");
		  return true;
	  }
	  else if(key<a[row][col]) {
		  row--;
	  }
	  else {
		  col++;
	  }
	  }
	  System.out.println("key is not present inside this matrix");
	  return false;
	  
  }
}
