package recursion;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PossibleSubArray {
	  public static void printSubarrays(int[] arr, int start, int end) {

	        // Base condition
	        if (start == arr.length) {
	            return;
	        }

	       
	        if (end < arr.length) {

	            for (int i = start; i <= end; i++) {
	                System.out.print(arr[i] + " ");
	            }

	            System.out.println();

	            printSubarrays(arr, start, end + 1);
	        } 
	        else {
	            printSubarrays(arr, start + 1, start + 1);
	        }
	    }

	    public static void main(String[] args) {

	        int[] arr = {1, 2, 3};

	        printSubarrays(arr, 0, 0);
	    }
} 
