package stream_question;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class FrequencyOfEachWord {
   public static void main(String[] args) {
	String [] s={"sipu","kunu","omm","kunu","sipu"};
	     Map<String,Long>res=  Arrays.stream(s)
	       .collect(Collectors.groupingBy(
	    		   word->word,
	    		   Collectors.counting()))
	       .entrySet()
	       .stream()
	       .collect(Collectors.toMap(
	    		   word->word.getKey(),
	    		   word->word.getValue()));
	     System.out.println(res);
}
}
