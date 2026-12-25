package dailyPratice;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TrgetSumPair {
  public static void main(String[] args) {
	int a[]= {2, 4, 3, 5, 7, 8, 1};
	int target=9;
	
	for(int i=0;i<a.length-1;i++) {
		
		for(int j=i+1;j<a.length;j++) {
			if(a[i]+a[j]==target) {
				System.out.println(a[i]+","+a[j]);
				break;
			}
		}
	}
	
	
	
}
}  
