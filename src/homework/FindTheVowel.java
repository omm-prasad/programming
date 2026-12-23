package homework;

public class FindTheVowel {
public static void main(String[] args) {
	String s="java is easy";
	String vowel="aeiou";
	for(int i=0;i<s.length()-1;i++) {
		if(vowel.contains(s.charAt(i)+"")) {
			System.out.println(s.charAt(i)+"=>is Vowel");
		}
	}
}
}
