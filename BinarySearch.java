public class BinarySearch {
	public static void main(String[] args) {
		int [] nums = {1,2,3,4,5,6,7,8,9,10};
		int target = 7;
		int left = 0;
		int right = nums.length-1;
		while(left<=right) { // 0<=9 // 5<=9 // 5<=9 // 6<=6
			int mid = (left+right)/2; // 4 // 7 // 5 // 6
			if(nums[mid]==target) { // 5==7 // 8==7 // 6==7 // 7==7
				System.out.println("Found at : "+mid); // Found
				break;				
			}else if(nums[mid]<target) { // 5<7=true // 8<7=false // 6<7
				left = mid+1; // 4+1=5 // 5+1=6
				System.out.println("left");
			}else {
				right = mid-1; // 7-1=6
				System.out.println("right");
			}
		}
	}
}
