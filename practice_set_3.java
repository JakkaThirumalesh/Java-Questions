public class practice_set_3 {
	public static void main(String[] args) {
		int[] arr = {0, 0, 1, 0, 1, 0, 1, 0, 1, 0};
		int i = 0;
		int jumps = 0;
		while (i < arr.length - 2) {
			if (i + 3 < arr.length && arr[i + 3] == 0) {
		        i += 3;
		    }else if (i + 2 < arr.length && arr[i + 2] == 0) {
		        i += 2;
		    } else {
		        i += 1;
		    }
		    jumps++;
		}
		System.out.println("Jumps: " + jumps);
	}
}


// hour glass problem