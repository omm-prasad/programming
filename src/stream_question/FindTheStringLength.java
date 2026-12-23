package stream_question;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindTheStringLength {
  public static void main(String[] args) {
	String s[]= {"omm","barishuu","sipiuuuuu","subh","rainyQueen"};
	
	List<String>res=Arrays.stream(s)
	.filter(string->string.length()>5)
	.collect(Collectors.toList());
	System.out.println(res);
}
}
