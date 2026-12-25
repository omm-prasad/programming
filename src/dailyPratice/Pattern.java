package dailyPratice;

public class Pattern {
 public static void main(String[] args) {
	int n=7;
	int a[][]=new int[7][7];
	int ele=1;
	
	for(int i=1;i<=n;i++) {
		int print=n-i;
		
		for(int j=1;j<=n;j++) {
			if(j<=print) {
				System.out.print(ele+" ");
			}
			else {
				System.out.print(i+" ");
			}
		}
		System.out.println();
		
	}
}
}
