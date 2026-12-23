package Apnacollege;

import java.util.ArrayList;

public class Employee {
  int id;
  String name;
  int salary;
  
  Employee(int id,String name,int salary){
	  this.id=id;
	  this.name=name;
	  this.salary=salary;
  }
  public static void main(String[] args) {
	  ArrayList<Employee> list=new ArrayList<>();
	list.add(new Employee(1,"sipu",1000));
	list.add(new Employee(2,"omm",20000));
	list.add(new Employee(3,"jena",3000));
	
  }
}
