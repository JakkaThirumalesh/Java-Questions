import java.util.Arrays;

public class Bubble_sort {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] nums= {9,8,7,6,5,4,3,2,1};
		System.out.println("before sorting    :");
		System.out.println(Arrays.toString(nums));
		int temp=0;
		int size=nums.length;
		for(int i = 0;i<size;i++) {
			for(int j=0;j<size-1;j++) {
				if(nums[j]>nums[j+1]) {
					temp=nums[j];
					nums[j]=nums[j+1];
					nums[j+1]=temp;	
				}
			}
			System.out.println("after sorting");
			System.out.println(Arrays.toString(nums));
		}
	}
}