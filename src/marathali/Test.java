package marathali;

import java.util.Arrays;

public class Test {
   public static void main(String[]args) {
//	   int []a=new int[3];
//	   a[0]=21;
//	   a[1]=22;
//	   a[2]=33;
//	   
//	   System.out.println(a[0]);
//	   System.out.println(a.length);
	   
	   
//	   String []s=new String[4];
//	   s[0]="sipu";
//	   s[1]="kunu";
//	   s[2]="babula";
//	   s[3]="omm";
//	   
//	   for(int i=0;i<s.length;i++) {
//		   System.out.print(s[i]+" ");
//	   }
	   
//	   int []a= {12,3,45};
//	   for(int i=0;i<a.length;i++) {
//		   System.out.println(a[i]);
//	   }
//	   System.out.println(Arrays.toString(a));
//	   
//	   for(int x:a)
//		   System.out.print(x+" ");
//	   
	  
//	   String[]s= {"sipu","omm"};
//	   for(int i=0;i<s.length;i++) {
//		   s[i]=s[i].toUpperCase();
//	   }
//	   System.out.println(Arrays.toString(s));
	   
//	   int []a= {1,2,3};
//	   for(int i=0;i<a.length;i++) {
//		   a[i]=a[i]*a[i];
//	   }
//	   System.out.println(Arrays.toString(a));
	   
	   
	   
	  //Q:WAp to print the even element in this given array
	   
//	  int a[]= {1,2,3,4,5,6,7,8,9,10};
//	  for(int i=0;i<a.length;i++) {
//		  if(a[i]%2==0) {
//			  System.out.print(a[i]+" ");
//		  }
//		  if(i%2==0) {
//			  System.out.print(a[i]+" ");
//		  }
//	  }
	   
	   //Q:WAP to print sum of two array
//	   int a[]= {1,2,3};
//	   int b[]= {1,2,3};
//	   int c[]=new int[3];
//	   for(int i=0;i<a.length;i++) {
//		   c[i]=a[i]+b[i];
//	   }
//	   System.out.println(Arrays.toString(c));
	   
	  //QWAp to print count odd element in given array
//	   int a[]= {1,2,3,4,5};
//	   int count=0;
//	   for(int i=0;i<a.length;i++) {
//		   if(a[i]%2!=0) {
//			   count++;
//		   }
//		   
//	   }
//	   System.out.println(count);
	  int a[]= {1,2,3};
	  int b[]= {1,2,3,4,5,6};
	  int c[]=new int[b.length];
	  int maxLength=Math.max(a.length, b.length);
	  
	  int i=0;int j=0;int k=0;
	  
	  while(i<a.length) {
		  c[k]=a[i]+b[i];
		  i++;
		  j++;
		  k++;
	  }
	  while(j<b.length) {
		  c[k]=b[j];
	  }
	  System.out.println(Arrays.toString(c));
	 
   }
}
