package stream_question;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import java.util.stream.Collectors;

public class Frequency {
  public static void main(String[] args) {
	List<Integer> list=Arrays.asList(
			10,20,20,30,10,40,40);
	     Map<Integer,Long> map=list.stream()
	    		 .collect(Collectors.groupingBy
	    		  (n -> n,Collectors.counting()));
	     
	   System.out.println(map);   
			
			
}
}
