package stream_question;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DuplicatesCharacter {
  public static void main(String[] args) {
	HashSet<Character> set=new HashSet();
	  String s="bananakmkledj";
	  System.out.println("duplicate elemnt is:");
	  System.out.println("-------------------");
	  Map<Character,Long> res=s.chars()
	  .mapToObj(c->(char)c)
	  .collect(Collectors.groupingBy(
			  ch->ch,
			  Collectors.counting()))
	  .entrySet()
	  .stream()
	  .filter(entry->entry.getValue()>1)
	  .collect(Collectors.toMap(entry->entry.getKey(),entry->entry.getValue()));
	  
	  System.out.println(res);
	  
	  System.out.println("-----------------------------------------");
	  System.out.println();
	  System.out.println();
	  
	  System.out.println("find the duplicate using the hashset");
	  System.out.println("-----------------------------------------");
	  
	 List<Character> result=s.chars()
	  .mapToObj(c->(char)c)
	  .filter(ch->!set.add(ch))
	  .collect(Collectors.toList());
	 System.out.println(result);
}
}
