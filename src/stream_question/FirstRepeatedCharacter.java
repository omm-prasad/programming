package stream_question;

import java.util.stream.Collectors;

public class FirstRepeatedCharacter {
  public static void main(String[] args) {
	String s="bananan";
	System.out.println("first repeating character is");
	System.out.println("-------------------------------");
	  s.chars()
	  .mapToObj(c->(char)c)
	  .collect(Collectors.groupingBy(
			  ch->ch,
			  Collectors.counting()))
	  .entrySet()
	  .stream()
	  .filter(ch->ch.getValue()>1)
	  .limit(1).forEach(System.out::println);
	  
}
}
