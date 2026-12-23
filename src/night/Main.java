package night;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class Main {
   public static void main(String[] args) {
	List<Employee> list=new ArrayList<Employee>();
	Employee e=new Employee("omm","it",1000);
	Employee e1=new Employee("sipu","it",100000);
	Employee e2=new Employee("kunu","manager",2000);
	Employee e3=new Employee("babula","it",509);
	list.add(e);list.add(e1);list.add(e2);list.add(e3);
	
	
		    list.stream()
		    .sorted(Comparator.comparingInt((Employee s)->s.getSalary()).reversed())
		    
		    .forEach(System.out::println);
		    	
   }
   
	
	
}
