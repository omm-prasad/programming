package homework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Employee {
   int salary;
   String name;
   int age;
   public static void main(String[]args) {
	 Employee e1=new Employee(100,"omm",22);
	 Employee e2=new Employee(23,"barish",22);
	 Employee e3=new Employee(1322,"kunu",23);
	 Employee e4=new Employee(141,"mama",22);
	 Employee e5=new Employee(1987,"manasa",22);
	 Employee e6=new Employee(9770,"lykha",23);
	 
	 List<Employee> list=new ArrayList();
	 list.add(e1);
	 list.add(e2);
	 list.add(e3);
	 list.add(e4);
	 list.add(e5);
	 list.add(e6);
	 
//	 System.out.println(list);
	 
	 for(Employee e:list) {
		 
		 if(e.salary>1000) {
			 e.salary+=10000;  //add salary 10000 
		 }
		 System.out.println(e.name+"=>"+e.salary);
	 }
   }
   Employee(int salary,String name,int age){
	   this.salary=salary;
	   this.age=age;
	   this.name=name;
   }
   @Override
   public String toString() {
       return "salary=" + salary + "name=" + name + "age=" + age + "";
   }
   
   
	
   }

