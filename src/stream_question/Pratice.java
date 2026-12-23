package stream_question;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class Pratice {
  public static void main(String[] args) {
	    String s="hello";
		List<Character> list=
				s.chars()
				.mapToObj(c->(char)c)
				.map(Character::toUpperCase)
				.collect(Collectors.toList());
		System.out.println(list);
	}
 }
