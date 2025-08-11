// Finding missing Number from the array
public class practice_set_5 {
	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5,7,8,9,10};
		int n = arr[arr.length-1];
		int actualSum=n*(n+1)/2;
		int sumOfArr=0;
		for(int i=0;i<arr.length;i++) {
			sumOfArr+=arr[i];
		}
		System.out.println(actualSum-sumOfArr);
	}
}
