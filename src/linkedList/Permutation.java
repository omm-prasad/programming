package linkedList;

public class Permutation {
	

	    public static void main(String[] args) {
	        String str = "ABC";
	        permutation(str, "");
	    }

	    public static void permutation(String str, String ans) { //st=abc

	        // Base case
	        if (str.length() == 0) {
	            System.out.println(ans);
	            return;
	        }

	        // Recursive case
	        for (int i = 0; i < str.length(); i++) {//BC
	            char ch = str.charAt(i);//c

	            // Remove the current character
	            String remaining = str.substring(0, i) + str.substring(i + 1);//1
	           

	            // Recursive call
	            permutation(remaining, ans + ch);//ABC
	        }
	    }
	}

