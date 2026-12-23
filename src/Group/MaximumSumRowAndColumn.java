package Group;

public class MaximumSumRowAndColumn {
	public static void main(String[] args) {
        int [][]a= {
        		{1,2,3,4},
        		{4,5,6,7},
        		{7,4,3,1}
        };
        int sum1=0;
        int sum2=0;
        int row=0;
        int column=0;
        
        for(int i=0;i<a.length;i++) {
        	    for(int j=0;j<a[i].length;j++) {
        	    	  sum1+=a[i][j];
        	    	  
        	    	  if(sum1>row) {
        	    		  row=sum1;
        	    		  
        	    	  }
        	    }
        	    sum1=0; 
        }
       
    	       for(int j=0;j<a.length;j++) {
    	    	       for(int k=0;k<a.length;k++) {
    	    		   sum2+=a[j][k];
    	    		   if(column<sum2) {
    	    			   column=sum2;
    	    		   }
    	    		  
    	    	   }
    	    	   sum2=0;
    	   }
     
        System.out.println("row is:"+row);
        System.out.println("column is:"+column);
        
}    
	}
