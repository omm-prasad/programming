package stream_question;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReturnTripltesUniqueElements {
   public static void main(String[] args) {
	   List<Integer> list1=Arrays.asList(-1,0,1,2,4,-1,2,1);
	     int length=3;
	     int size=list1.size();
	     System.out.println(size);
	     List<List<Integer>> list=new ArrayList();
	
	   for(int i=0;i<list1.size();i=i+3) {
		
		  if(size-i>=3) {
			 if((list1.get(i)!=list1.get(i+1) && list1.get(i)!=list1.get(i+2)) 
					&& list1.get(i+1)!=list1.get(i+2)) {
				    ArrayList list2=new ArrayList();
				    list2.add(list1.get(i));
				    list2.add(list1.get((i+1)));
				    list2.add(list1.get((i+2)));
				    
				    list.add(list2);
		    	}
	   }
	}
	   System.out.println(list);
	
}
}
