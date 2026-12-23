package java8features;

@FunctionalInterface
interface Union {
	void union(int[] a, int[] b);
}

public class UnionOf2Array {
	public static void main(String[] args) {
		Union uni = (a, b) -> {
			for (int n : a) {
				for (int num : b) {
					if (n == num) {
						System.out.println("duplicate element is:" + n);
					}
				}
			}
		};

		uni.union(new int[] { 2, 3 }, new int[] { 1, 2, 3 });
	}
}
