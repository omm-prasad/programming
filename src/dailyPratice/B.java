package dailyPratice;

//smallest and second smallest
public class B {
  public static void main(String[] args) {
	int a[]={30, 10, 50, 5, 20, 8};
	
	int small=Integer.MAX_VALUE;
	int small2=Integer.MAX_VALUE;
	
	for(int i=0;i<a.length;i++) {
		if(a[i]<small) {
			
			small2=small;
			small=a[i];
		}
		else if(a[i]<small2 && a[i]>small) {
			small2=a[i];
			
		}
	}
	System.out.println(small);
	System.out.println(small2);
	
}
}
