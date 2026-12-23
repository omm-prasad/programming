package Program;

import java.util.regex.Matcher;

import java.util.regex.Pattern;

public class RegularExpression {
	public static void main(String[] args) {
		String matcher = "mabcdabxyabc";
		String pattern = "ab";
		Pattern p = Pattern.compile(pattern);
		Matcher m = p.matcher(matcher);
		int count = 0;
		while (m.find()) {
			System.out.println(m.group());
			count++;
		}
		System.out.println(count);
	}
}
