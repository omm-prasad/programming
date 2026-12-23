package SelfStudy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamApiReduce {
  public static void main(String[] args) {
//	List<String> list=Arrays.asList("sipu","omm","barsha");
//	List<String> res = list.stream()
//	        .map(c -> c.toUpperCase())
//	        .collect(Collectors.toList());

//  List<Integer> list=Arrays.asList(1,3,3,4,5,10,6,7,6,5,9);
//  List<Integer> res=
//		  list.stream().distinct().sorted(Comparator.comparingInt(Integer::intValue).reversed())
//		  .limit(3)
//		  .collect(Collectors.toList());
//  System.out.println(res);
	   int n=1331;
	  int comp=n;
	  int res=isPalindrome(n);
	  System.out.println(res==comp);
  }	 
  public static int isPalindrome(int n) {
	  int rev=0;
	  int rem=n%10;
	  if(n==0) {
		  return rev*10+rem;
	 }
	  rev=isPalindrome(n=n/10);
	  return rev*10+rem;
  }
}  
