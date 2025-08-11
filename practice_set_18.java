// 2.Find the Largest Element in an Array
public class practice_set_18 {
	public static void main(String[] args) {
		int[] arr= {7,2,43,23,76,435,867,56,45,10};
		int max=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		System.out.println("Largest : "+max);
	}
}
