package Program;

public class FindIndex {
 public static void main(String[] args) {
	int a[]= {3,2,4,5,6,2,7,2,2};
	int key=2;
	findindex(a,key,0);
	
	
}
 public static void findindex(int a[],int key,int index) {
	 if(index==a.length) {
		 return;
	 }
	 if(a[index]==2) {
		 System.out.print(index+" ");
	 }
	findindex(a,2,index+1);
 }
}
