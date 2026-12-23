package stream_question;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupLength {
   public static void main(String[] args) {
	List<String> list=Arrays.asList("Sipu","kunu","babaula","mikunu","nagana","lipun","bapun");
	
	         Map<Integer,List<String>> res= list.stream()
	          .collect(Collectors.groupingBy(
	        		  String::length));
	         
	         System.out.println(res);
	
}
}
