package Program;

public class MaxSum {
	public static void main(String[] args) {
		int a[] = { 1, 2, 3, 4, 5 };
		System.out.println(maxsum(a));
	}

	public static int maxsum(int a[]) {

		int currsum = a[0];
		int max = a[0];

		for (int i = 1; i < a.length; i++) {
			currsum = Math.max(max, currsum + a[i]);
			max = Math.max(max, currsum);
		}
		return max;

	}
}
