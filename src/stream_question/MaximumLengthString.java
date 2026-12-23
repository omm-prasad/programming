package stream_question;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class MaximumLengthString {
  public static void main(String[] args) {
	String []s= {"barsha","barish","baby","kutu","gelhu"};
	  
	List<String> res=Arrays.stream(s)
	.filter(ch->ch.startsWith("b"))
	.collect(Collectors.toList());
	
	System.out.println(res);
	
	
}
}
