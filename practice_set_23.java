// Binary Search Implementation
public class practice_set_23 {
	public static void main(String[] args) {
		int[] nums = {1,2,3,4,5,6,7,8,9};
		int target = 4;
		int left = 0;
		int right = nums.length-1;
		
		while(left<=right) {
			int mid = (left+right)/2;
			if(nums[mid]==target) {
				System.out.println("Found at : "+mid); 
				break;
			}else if(nums[mid]<target) {
				left=mid+1;
				System.out.println("Left");
			}else {
				right=mid-1;
				System.out.println("Right");
			}
		}
	}
}
