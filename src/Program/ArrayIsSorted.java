package Program;

public class ArrayIsSorted {
public static void main(String[] args) {
	int a[]= {1,7,3,4,5};
	System.out.println(isSorted(a,0));
}
public static boolean isSorted(int a[],int i) {
	if(i==a.length-1) {
		return true;
	}
	else if(a[i]>a[i+1]) {
		return false;
	}
	   return isSorted(a,i+1);
}
}
