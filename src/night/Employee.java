package night;

public class Employee {
 private String name;
 private String department;
 int salary;
  public int getSalary() {
	return salary;
}
 public void setSalary(int salary) {
	this.salary = salary;
 }
  Employee(String name,String department,int salary){
	  this.name=name;
	  this.department=department;
	  this.salary=salary;
  }
  
  public String getName() {
	return name;
  }
  public void setName(String name) {
	this.name = name;
  }
  public String getDepartment() {
	return department;
  }
  public void setDepartment(String department) {
	this.department = department;
  }
  public String toString() {
	  return name;
  }
  
}
