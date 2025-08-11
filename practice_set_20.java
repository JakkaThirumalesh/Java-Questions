
public class practice_set_20 {
	public static void main(String[] args) {
		 int[] arr1 = {1, 3, 5, 7};
	     int[] arr2 = {2, 4, 6, 8};
	     
	     int n1 = arr1.length;
	     int n2 = arr2.length;
	     
	     int[] merged = new int[n1+n2];
	     
	     int i=0;
	     int j=0;
	     int k=0;
	     
	     while(i<n1 && i<n2) {
	    	 if(arr1[i]<arr2[i]) {
	    		 merged[k++]=arr1[i++];
	    	 }
	    	 else {
	    		 merged[k++]=arr2[j++];
	    	 }
	     }
	     
	     while(i<n1) {
	    	 merged[k++]=arr1[i++];
	     }
	     
	     while(j<n2) {
	    	 merged[k++]=arr2[j++];
	     }
	     for(int num:merged) {	     
	    	 System.out.println(num);
	     }
	}
}
