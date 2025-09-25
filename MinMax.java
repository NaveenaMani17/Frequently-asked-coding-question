import java.util.Scanner;

public class MinMax {
    public static void main (String args[]) {
    	
    	Scanner sc=new Scanner(System.in);
    	int n=sc.nextInt();
    	int[] arr=new int[n];
    	
    	for(int i=0;i<n;i++) {
    	       arr[i]=sc.nextInt();
    		
    	}
    	int[] ans= Minmax(arr,n);
    	System.out.print(arr[0]+" "+arr[1]);
    	 
    }
    
    public static int[] Minmax(int arr[],int n) {
    	int min=arr[0];
    	int max=arr[0];
    	
    	
    	for(int i=1;i<n;i++) {
    		if(min>arr[i]) {
    		    min=arr[i];
    		}
    		   if(max<arr[i]) {
    			   max=arr[i];
    		}
    	}
    	
    	return new int[] {min,max};
    	
    }
}
  
