package stream_question;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class LongestStrin1 {
    public static void main(String[] args) {
		List<String> list=Arrays.asList("Java", "SpringBoot", "SQL", "Hibernate");
		
		Optional<String>optional=list.stream()
				.max(Comparator.comparingInt(String::length));
	}
} 
