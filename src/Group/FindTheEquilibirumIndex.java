package Group;

public class FindTheEquilibirumIndex {
   public static void main(String[] args) {
	 
	   int a[]= {1,2,3,3,1,2};
	   int sum1=0;
	   int sum2=0;
	int left[]=new int[a.length/2];
	
	
	for(int i=0;i<left.length;i++) {
		sum1+=a[i];
	}
	if(a.length%2==0) {
		
	for(int i=left.length;i<a.length;i++) {
		sum2+=a[i];
	}
	}
	else {
		for(int i=left.length+1;i<a.length;i++) {
			sum2+=a[i];
		}
	}
	if(sum1==sum2) {
		System.out.println("it is equilibirum");
	}else {
		System.out.println("it is not equilibirum");
	}
}
}
