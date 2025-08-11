import java.util.ArrayList;
import java.util.List;

public class practice_set_27 {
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
				for(int k=0;k<2 && i<arr1.length; k++, i++) {
					firstArray.add(arr1[i]);
				}
				
				for(int k=0;k<2 && j<arr2.length; k++, j++) {
					secondArray.add(arr2[j]);
				}
			}
			else {
				for(int k=0;k<2 && i<arr1.length; k++, i++) {
					secondArray.add(arr1[i]);
				}
				
				for(int k=0;k<2 && j<arr2.length; k++, j++) {
					firstArray.add(arr2[j]);
				}
			}
			skipPhase=!skipPhase;
		}
		
		System.out.println("First Array : " + firstArray);
        System.out.println("Second Array : " + secondArray);
		
	}
}
