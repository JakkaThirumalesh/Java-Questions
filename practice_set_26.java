import java.util.ArrayList;
import java.util.List;

public class practice_set_26 {
	public static void main(String[] args) {
		int arr1[] = {1,3,5,7,9,11,13,15};
		int arr2[] = {2,4,6,8,10,12,14,16};
		
		List<Integer> firstArray = new ArrayList<>();
		List<Integer> secondArray = new ArrayList<>();
		
		int i=0;
		int j=0;
		boolean skipPhase = true;
		
		while(i<arr1.length || j<arr2.length) {
			if(skipPhase) {
				for(int k=0;k<2 && i<arr1.length; k++, i++) { // k=0 i=0 // k=1 i=1 // k=2 i=2 // k=0 i=4 // k=1 i=5 // k=2 i=6
					firstArray.add(arr1[i]); // 1 3 9 11
				}
				
				for(int k=0;k<2 && j<arr2.length; k++, j++) { // k=0 j=0 // k=1 j=1 // k=2 j=2 // k=0 j=4 // k=1 j=5 // k=2 j=6 
					firstArray.add(arr2[j]); // 2 4 10 12
				}
			}
			else {
				for(int k=0;k<2 && i<arr1.length; k++, i++) { // k=0 i=2 // k=1 i=3 // k=2 i=4 // k=0 i=6 // k=1 i=7 // k=2 i=8
					secondArray.add(arr1[i]); // 5 7 13 15
				}
				
				for(int k=0;k<2 && j<arr2.length; k++, j++) { // k=0 j=2 // k=1 j=3 // k=2 j=4 // k=0 j=6 // k=1 j=7 // k=2 j=8
					secondArray.add(arr2[j]); // 6 8 14 16
				}
			}
			skipPhase=!skipPhase; // false // true
		}
		
		System.out.println("First Array : " + firstArray);
        System.out.println("Second Array : " + secondArray);
		
	}
}
