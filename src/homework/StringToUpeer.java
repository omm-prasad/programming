package homework;

import java.util.ArrayList;
import java.util.List;

public class StringToUpeer {
  public static void main(String[] args) {
	List<String> list=new ArrayList();
	list.add("sipu"); list.add("kunu"); list.add("omm"); list.add("babula");
	
	for(int i=0;i<list.size();i++) {
		if(i%2==0) {
			String s=list.get(i);
			s=s.toUpperCase();
			list.set(i, s);
		}
	}
	System.out.println(list);
}
}
