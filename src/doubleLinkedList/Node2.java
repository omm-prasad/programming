package doubleLinkedList;

public class Node2 {
   Object ele;
   Node2 next;
   Node2 prev;
   Node2(Object ele){
	   this.ele=ele;
	   }
   Node2(Object ele,Node2 next,Node2 prev){
	   this.ele=ele;
	   this.next=next;
	   this.prev=prev;
   }
}
