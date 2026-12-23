package BinarySearchTree;

public class A{
	int age;
	String name;
	A(int age,String name){
		this.age=age;
		this.name=name;
	}
	A(A a){
		this.name=a.name;
		this.age=a.age;
	}
	public static void main(String[] args) {
		A a=new A(22,"sipu");
		A a1=new A(a);
		System.out.println(a1.name);
	}
}