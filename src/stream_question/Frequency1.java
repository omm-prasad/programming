package stream_question;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Frequency1 {
  public static void main(String[] args) {
	List<Integer> list=Arrays.asList(1,2,3,4,5,54,33,2,1,1,2,2,4,4,3);
	
	List<Integer> list1 =list.stream()
			.filter(n->n%2==0)
			.distinct()
			.collect(Collectors.toList());
	
	System.out.println(list1);
}				
}
