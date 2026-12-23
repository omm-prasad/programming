package marathali;

import java.util.Arrays;

public class MergeSort {
	public static void main(String[]args) {
		int a[]= {5,4,2,1};
		mergeSort(a);
	}
		
		public static void mergeSort(int a[]) {
	
	  int mid=(a.length)/2;
	  int left[]=new int[mid];
	  int right[]=new int[a.length-left.length];
	  int temp[]=new int[a.length];
	  for(int k=0;k<mid;k++) {
		  left[k]=a[k];
	  }
	  for(int m=mid;m<a.length;m++) {
		  right[m-mid]=a[m];
	  }
	  
	  for(int s=0;s<left.length;s++) {
		  for(int i=1;i<left.length;i++) {
			  if(left[s]>left[i]) {
				  int t=left[s];
				  left[s]=left[i];
				  left[i]=t;
			  }
		  }
	  }
	  for(int s=0;s<right.length;s++) {
		  for(int i=1;i<right.length;i++) {
			  if(right[s]>right[i]) {
				  int t=right[s];
				  right[s]=right[i];
				  right[i]=t;
			  }
		  }
	  }
	  
	  int i=0;
	  int j=0;
	  int k=0;
	 
	  while(i<left.length&&j<right.length) {
		  if(left[i]<right[j]) {
			  temp[k]=left[i];
			  i++;
			  k++;
		  }
		  else {
			  temp[k]=right[j];
			  k++;
			  j++;
		  }
	  }
	  while(i<left.length) {
		  temp[k]=left[i];
		  k++;
		  i++;
	  }
	  while(j<right.length) {
		  temp[k]=right[j];
		  k++;
		  j++;
		  
	  }
	  for(int l=0;l<temp.length;l++) {
		  System.out.print(temp[l]+" ");
	  }
		
}
}
