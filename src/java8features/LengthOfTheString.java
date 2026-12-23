package java8features;

@FunctionalInterface
interface Length {
	int length(String s);
}

public class LengthOfTheString {
	public static void main(String[] args) {
		Length length = (s) -> {
			char ch[] = s.toCharArray();
			int count = 0;
			for (char ch1 : ch) {
				count++;
			}
			return count;
		};
		System.out.println(length.length("abcd"));
	}
}
