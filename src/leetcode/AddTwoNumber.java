package leetcode;

public class AddTwoNumber {
	public static void main(String[]args) {
       LinkedList l1=new LinkedList(9);
       l1.next=new LinkedList(5);
       l1.next.next=new LinkedList(7);
       
       LinkedList l2=new LinkedList(8);
       l2.next=new LinkedList(6);
       l2.next.next=new LinkedList(3);
       
       printValue(addTwoNumbers(l1,l2));
	}
	public static LinkedList addTwoNumbers(LinkedList l1,LinkedList l2) {
		 
		 LinkedList curr=null;
		 int val=0;
		 
		 while(l1!=null || l2!=null|| val!=0) {
			 int sum=val;
			 if(l1!=null) {
				 sum=sum+l1.value;
				 l1=l1.next;
			 }
			 if(l2!=null) {
			     sum=sum+l2.value;
			     l2=l2.next;
			 }
			
			 curr=new LinkedList(sum%10);
			 
			 val=sum/10;
			 System.out.println(curr);
			 curr=curr.next;
			
			 
		 }
		 return curr;
	}
	public static void printValue(LinkedList curr) {
		while(curr!=null) {
			System.out.print(curr.value);
			curr=curr.next;
		}
	}
	  
}
class LinkedList{
	LinkedList next;
	int value;
	LinkedList(int value){
		this.value=value;
		}
	@Override
    public String toString() {
        return "LinkedList{value=" + value + "}";
    } 
}