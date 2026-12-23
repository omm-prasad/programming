package slidiingWindow;

import java.util.ArrayList;

public class NumberOfVowels {
    public static void main(String[] args) {
		String s="abciiidef";
		ArrayList<Integer> list=new ArrayList();
		
		int count=0;
	    int k=3;
	    for(int i=0;i<k;i++) {
	    	  if(isVowel(s.charAt(i))) {
	    		  count++;
	    	  }
	    }
	    int maxValue=count;
	    for(int i=k;i<s.length();i++) {
	    	    if(isVowel(s.charAt(i-k))) {
	    	    	    count--;
	    	    }
	    	    if(isVowel(s.charAt(i))) {
	    	    	   count++;
	    	    }
	    	    
	    	    if(maxValue<count) {
	    	    	  maxValue=count;
	    	    	  list.clear();
	    	    	  list.add(i-2);
	    	    	  list.add(i-1);
	    	    	  list.add(i);
	    	    }
	    }
	    
	    for(int i=0;i<list.size();i++) {
	    	    System.out.print(s.charAt(list.get(i))+" ");
	    }
	    System.out.println();
	    System.out.println(maxValue);
		
	}

	private static boolean isVowel(char ch) {
		if("aeiou".indexOf(ch)!=-1) {
			return true;
		}
		return false;
	}
}
