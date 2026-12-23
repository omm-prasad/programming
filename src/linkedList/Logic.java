package linkedList;

public class Logic {
    Node head;
    int count=0;
    
    public void add(Object ele) {
    	   Node n=new Node(ele);
    	   if(head==null) {
    		   head=n;
    		   count++;
    		   return;
    	   }
    	   Node curr=head;
    	   while(curr.next!=null) {
    		   curr=curr.next;
    		   curr.next=n;
    		   count++;
    	   }
    	  
    }
    public void addFirst(Object ele) {
		    Node n=new Node(ele);
		    n.next=head;
		    head=n;
		    count++;
		    
	   }
    public void add(Object ele,int index) {
    	if(index<0||index>size()) throw new IndexOutOfBoundsException();
    	     if(index==0) {
    	    	 addFirst(ele);
    	    	 return;
    	     }
    	     Node n=new Node(ele);
    	     Node curr=head;
    	     for(int i=1;i<index;i++) {
    	    	   curr=curr.next;
    	    	   
    	     }
    	     n.next=curr.next;
    	     curr.next=n;
    	     count++;
    	    	 
    }
	private int size() {
		
		return 0;
	}
}
