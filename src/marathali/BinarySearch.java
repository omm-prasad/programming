package marathali;

public class BinarySearch {
	
public static void main(String[]args) {
	int a[]= {5,2,3,4};
	System.out.println("index is==>"+search(a));
}
	public static int search(int a[]) {
  
  int key=4;
  int st=0;
  int end=a.length;
  
  while(st<end) { 
	  int mid=(st+end)/2;
	  if(a[mid]==key) return mid;
	  
	  else if(a[mid]>key) {
		  end=mid-1;;
	  }
	  else if(a[mid]<key) {
		  st=mid+1;
	  }
  }
  return -1;
	}
	
  
}
