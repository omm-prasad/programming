package dailyPratice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

//remove duplicates
public class P {
  public static void main(String[] args) {
	
	  List<Integer> list = new ArrayList<> 
	                       (Arrays.asList(10, 20, 30, 20, 40, 10, 50));
	  LinkedHashSet<Integer> set=new LinkedHashSet<Integer>();
	  
	  for(int i=0;i<list.size();i++) {
		  
		  set.add(list.get(i));
	  }
	  System.out.println(set);
			  
			  
}
}
