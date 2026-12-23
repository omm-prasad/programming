package doubleLinkedList;

public class LLogic  {
   Node2 head;
   int count=0;
   Node2 tail;
   
   public void add(Object ele) {
	   Node2 n=new Node2(ele);
	   if(head==null) {
		   head=n;
		   count++;
		   tail=head;
		   return;
	   }
	   Node2 curr=head;
	   while(curr.next!=null) {
		   curr=curr.next;
		   curr.next=n;
		   n.prev=curr;
		   tail=n;
		   count++;
		   
	   }
   }
   public int size() {
	   return count;
   }
   public void display() {
	   Node2 curr=head;
	   while(curr!=null) {
		   System.out.println(curr.ele);
		   curr=curr.next;
	   }
   }
   public void revdisplay() {
	   Node2 curr=tail;
	   while(curr!=null) {
		   System.out.println(curr.ele);
		   curr=curr.prev;
	   }
   }
   
}
