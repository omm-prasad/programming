package theorypart;

public class Encapsu {
	private int salary=10;
	public   void setSalary(int salary) {
		this.salary=salary;
		
	}
	public int getSalary() {
		return salary;
	}
   
	public static void main(String[] args) {
	     
		Encapsu a=new Encapsu();
		Encapsu a1=new Encapsu();
		Encapsu a2=new Encapsu();
		
		a.setSalary(20);
		
	}
	
}
