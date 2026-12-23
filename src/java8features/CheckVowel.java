package java8features;

import java.util.HashMap;

interface Vowel {
	void vowel(char ch);
}

public class CheckVowel {
	public static void main(String[] args) {
		Vowel vowel = (ch) -> {
			String s = "aeiou";
			if (s.contains(ch + "")) {
                 System.out.println("vowel");
			}else {
				 System.out.println(" Not vowel");
			}

		};
		vowel.vowel('a');
	}
}
