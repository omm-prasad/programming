package stream_question;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class SeparateEvenAndOddNumber {
  public static void main(String[] args) {
	ArrayList<Integer> list= new ArrayList(Arrays.asList(1,2,3,4,5,6,7,8,9,10));
	 List<Integer> list1= list.stream()
	  .filter(n->n%2==0)
	  
	  .collect(Collectors.toList());
	  
	 System.out.println(list1);
}
}
