import java.util.Arrays;

public class Selection_sort {
    public static void main(String[] args) {
        int[] nums = {1, 23, 45, 78, 965, 585, 8, 5};

        System.out.println("Before sorting:");
        System.out.println(Arrays.toString(nums));

        int size = nums.length;
        
        for (int i = 0; i < size - 1; i++) {
            int minIndex = i;
            
            // Find the minimum element in the unsorted part
            for (int j = i + 1; j < size; j++) {
                if (nums[j] < nums[minIndex]) {
                    minIndex = j;
                }
            }

            // Swap the found minimum element with the first element of the unsorted part
            int temp = nums[minIndex];
            nums[minIndex] = nums[i];
            nums[i] = temp;
        }

        System.out.println("After sorting:");
        System.out.println(Arrays.toString(nums));
    }
}