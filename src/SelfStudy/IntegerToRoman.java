package SelfStudy;

import java.util.HashMap;
import java.util.Map;

public class IntegerToRoman {
   public static void main(String[] args) {
	 int num=3749;
	 System.out.println(roman(num));
}
   public static StringBuffer roman(int num) {
	   StringBuffer sb=new StringBuffer();
	   int a[]= {1000,900,500,400,100,90,50,40,10,9,5,4,1};
	   String symbol[]= {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
	   
	   for(int i=0;i<a.length;i++) {
		   if(num>=a[i]) {
			   sb.append(symbol[i]);
			   num-=a[i];
		   }
	   }
	   return sb;
      
   
   }
}
