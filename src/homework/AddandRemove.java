package homework;

import java.util.ArrayList;
import java.util.List;

public class AddandRemove {
  public static void main(String[] args) {
	List<Integer> list=new ArrayList();
    list.add(10); list.add(23); list.add(24); list.add(56); list.add(90);
    System.out.print("original list:");
    System.out.println(list);
    for(int i=0;i<list.size();i++) {
    	  if(list.get(i)%2==0) {  //even element
    		  list.set(i, list.get(i)+10);
    	  }
    	  else {
    	  list.set(i, list.get(i)+30); //odd element
    }
    }
    System.out.print("After add number even or odd element:");
    System.out.println(list);
    

    for(int i=0;i<list.size();i++) {
    	  if(list.get(i)%2==0) {  //even element
    		  list.set(i, list.get(i)*10);
    	  }
    }
    System.out.print("After multiply 10  even number element:");
    System.out.println(list);
    
}
}
