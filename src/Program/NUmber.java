package Program;

public class NUmber {
   public static void main(String[] args) {
	int n=5;
	
	for(int i=1;i<=n;i++) {
		int value=1;
		for(int k=1;i<=n-i;k++) {
			System.out.print("");
		}
		for(int j=1;j<=i;j++) {
			System.out.print(value+" ");
			value++;
		}
		System.out.println();
	}
}
}
