package Program;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PrimeNumberRecus {
   public static void main(String[] args) {
	List<Integer> list=new ArrayList<Integer>();
	int n=1;
	 list=primeNumber(n);
	System.out.println(list);
 }
   public static List<Integer> primeNumber(int n){
	   List<Integer> list=new ArrayList();
	   if(n==5) {
		   list.add(n);
		   return list;
	   }
	    list=primeNumber(n+1);
	    list.add(n);
	    return list;  	
    } 
 }
