package Program;

import java.util.function.Function;

public class FunctionA {
	class Node{
		int data;
		Node next;
		Node(int data){
			this.data=data;
			this.next=null;
			}
	}
	Node head;

	public void add(int data) {
		Node node=new Node(data);
		if(head==null) {
			head=node;
			return;
		}
		Node temp=head;
		while(temp.next!=null) {
			temp=temp.next;
		}
		temp.next=node;
		
		
	}
	public void display() {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.data+"  ");
		
		     temp=temp.next;
		}
		
	}
	
	
	public void delete() {
		if(head==null) {
			return;
		}
		head=head.next;
	}
	public boolean search(int data) {
		Node temp=head;
		while(temp!=null) {
			if(temp.data==data) {
				return true;
			}
		}
		return false;
	}
	public void update(int value,int newData) {
		Node temp=head;
		while(temp!=null) {
			if(temp.data==value) {
				temp.data=newData;
				return;
			}
			temp=temp.next;
		}
		return;
		
	}
	
  public static void main(String[] args) {
	FunctionA list=new FunctionA();
	list.add(10);
	list.add(20);
	list.add(30);
	list.add(40);
	list.display();
	System.out.println(list.search(10));
	list.update(30, 78);
	System.out.println("After");
	list.display();
   }
}
