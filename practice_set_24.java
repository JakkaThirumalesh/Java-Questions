// Find the Second Largest Element in an Array
public class practice_set_24 {
	public static void main(String[] args) {
		int[] nums = {1,54,2,6,7,34,8,76,45,23};
		int max = nums[0];
		int secLarg = nums[0];
		
		for(int i=1;i<nums.length;i++) {
			if(nums[i]>max) {
				max=nums[i];
			}	
		}
		boolean found = false;
		for(int i=0;i<nums.length;i++) {
			if(nums[i]!=max) {
				if(!found || nums[i] > secLarg) {
					secLarg=nums[i];
					found=true;
				}
			}
		}
		if(found) {
			System.out.println("Second largest element is : "+secLarg);
		}else {
			System.out.println("No Second largest element found.");
		}
	}
}
