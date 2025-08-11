public class Linear_Search {

	public static void main(String[] args) {
		int [] nums= {1,2,3,4,5,6};
		int target=3;
		int result = LinearSearch(nums,target);
		if(result!=-1) {
			System.out.println("the value is found at index "+result);
		}
		else {
			System.out.println("the index is not found");
		}

	}
	public static int LinearSearch(int[]nums,int target) {
		for(int i = 0;i<nums.length;i++) {
			if(nums[i]==target) {
				return i;
			}
		}
		return -1;
	}
}