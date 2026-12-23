package stream_question;

import java.util.Map;
import java.util.stream.Collectors;

public class FrequencyOfCharacter {
  public static void main(String[] args) {
	String s="abcdeabcde";
	    
	Map<Character,Long> res=s.chars()
	.mapToObj(c->(char)c)
	.collect(Collectors.groupingBy(
			ch->ch,
			Collectors.counting()));
	
	System.out.println(res);
}
}
