package hashsetimpl;

import org.w3c.dom.Node;

public class Logic {

	public void display() {
		for(int i=0;i<a.length;i++) {
			Node curr=a[i];
			while(curr!=null)
			{
				System.out.println(curr.ele);
				curr=curr.next;
			}
		}
	}
	public boolean remove(Object ele) {
		int index=Math.abs(ele.hashCode()%a.length);
		Node curr=a[index];
		Node prev=null;
		while(curr!=null) {
			if(curr.ELEMENT_NODE.equals(ele)) {
			if(prev==null)
			{
				a[index]=curr.next;
				count--;
				return true;
				
			}
			prev.next=prev.next.next;
			count--;
			return true;
			
			prev.next=prev.next.next;
			count--;
			return true;
		}
			return false;
		
	}
		
	}
	public boolean contains (Object ele) {
		int index=Math.abs(ele.hashCode()%a.length);
		Node curr=a[index];
		while(curr!=null) {
			if(curr.ELEMENT_NODE.equals(ele)) return true;
			curr=curr.next;
		}
		return false;
	}
	
}
