package linkedList;

public class Pattern {
	public static void main(String[] args) {
		int n = 3;
		int pt = 1;

		for (int i = 1; i <= n; i++) {

			for (int j = 1; j <= n - i; j++) {
				System.out.print(" ");
			}

			int x = 0;
			for (int k = 1; k <= pt; k++) {
				if (k <= i) {
					System.out.print(k);
					x = k;
				} else {
					x--;
					System.out.print(x);
				}

			}
			pt += 2;
			System.out.println();
		}

		pt = n;
		int sp = n;

		for (int i = 1; i < n; i++) {
			for (int j = 1; j < sp - i; j++) {
				System.out.print(" ");
			}
			int x = 0;
			for (int k = 1; k <= pt; k++) {
				if (k <= n - i) {
					System.out.print(k);
					x = k;
				} else {
					x--;
					System.out.print(x);
				}
			}
			System.out.println();
			pt -= 2;
			sp += 2;
		}

	}
}
