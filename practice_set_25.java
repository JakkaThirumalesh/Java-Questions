import java.util.ArrayList;
import java.util.List;

public class practice_set_25 {
	
	public static void main(String[] args) {
		int arr1[] = {1,3,5,7,9,11,13,15};
		int arr2[] = {2,4,6,8,10,12,14,16};
		
		List<Integer> firstArray = new ArrayList<>();
		List<Integer> secondArray = new ArrayList<>();
		
		int i=0;
		while(i<arr1.length) {
			for(int k=0;k<2 && i<arr1.length; k++, i++) {
				firstArray.add(arr1[i]);
			}
			i=i+2;
		}
		System.out.println("First Array");
		for(int x:firstArray) {
			System.out.println(x);
		}
		
		
		int j=0;
		while(j<arr2.length) {
			j=j+2;
			for(int k=0;k<2 && j<arr2.length; k++, j++) {
				secondArray.add(arr2[j]);
			}
		}
		System.out.println("Second Array");
		for(int x:secondArray) {
			System.out.println(x);
		}
	}
}
