package Program;

public class Number2 {
	public static void main(String[] args) {
		int n = 5;
		int st = n * 2 - 1;
		int sp = 0;
		for (int i = 1; i <= n; i++) {
			int value=1;
			for (int j = 1; j <= sp; j++) {
				System.out.print("  ");
			}
			for(int k=1;k<=st;k++) {
				System.out.print(value+" ");
				if(k<=st/2) {
					value++;
				}
				else {
					value--;
				}
			}
			System.out.println();
			sp++;
			st-=2;
		}
	}
}
