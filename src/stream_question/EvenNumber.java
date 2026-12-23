package stream_question;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class EvenNumber {
  public static void main(String[] args) {
	int a[]= {1,2,3,4,5,6,7,70,89,10};
	Arrays.stream(a)
			.filter(n->n%2==0).forEach(System.out::println);
}
}
