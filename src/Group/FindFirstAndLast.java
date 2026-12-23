package Group;

import java.util.Arrays;

public class FindFirstAndLast {
 public static void main(String[] args) {
	int arr[]= {5,7,7,7,7,7,8,8,10};
	int target=7;
	int a[]=findIndex(arr,target);
	System.out.println(Arrays.toString(a));
 }
	public static int[] findIndex(int []a,int target) {
	int index[]=new int[2];
    int j=1;
    int count=0;
	
	for(int i=0;i<a.length;i++) {
		if(a[i]==target) {
			index[index.length-1-j]=i;
			if(j==0) {
				j=0;
			}else {
				j--;
			}
			count++;
		}
	}
	if(count>=2) {
		return index;
	}
	return new int[] {-1,-1}	;
}
}
