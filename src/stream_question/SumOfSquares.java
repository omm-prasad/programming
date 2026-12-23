package stream_question;

import java.util.Arrays;

public class SumOfSquares {
   public static void main(String[] args) {
	int a[]= {1,2,3,4,5,6,24,5,8};
	         long res= Arrays.stream(a)
	          .filter(n->n%2==0)
	          .map(n->n*2)
//	          .reduce(0,(acc,sum)->acc+sum);
	          .sum();
	        	  
	  System.out.println(res);      	 
}
}
