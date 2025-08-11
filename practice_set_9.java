
public class practice_set_9 {
	public static void main(String[] args) {
		int[] arr = {1,4,3,4,6,7};
		int i=0;
		int j=0;
		System.out.println("hello");
		while(i<arr.length-1) {
			if(arr[i]==arr[j+1]) {
				System.out.println(j);
				j++;
			}
			i++;
		}
	}
}
