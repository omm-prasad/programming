package Program;

public class Target {
	public static void main(String[] args) {
		int foc = 10;
		int a[] = { 2, 3, 8, 7, 9 };

		target(a, foc);
	}

	public static void target(int a[], int foc) {
		for (int i = 0; i < a.length - 1; i++) {
			for (int j = i+1; j < a.length; j++) {
                  if(a[i]+a[j]==foc) {
                	  System.out.println(a[i]+" "+a[j]);
                  }
			}
		}
	}
}
