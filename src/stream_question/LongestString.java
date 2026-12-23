package stream_question;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class LongestString {
   public static void main(String[] args) {
	List<String> list=Arrays.asList("hii","bye","tata","ommjenba");
	
	Optional<String> optional=list.stream()
			                  .max(Comparator.comparingInt(String::length));
	System.out.println(optional.orElse(null))	;	                  
}
}
