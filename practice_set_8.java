import java.util.ArrayList;

public class practice_set_8 {
	public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>();
		int evenSum=0;
		for(int i=1;i<=20;i++) {
			arr.add(i);
			if(arr.get(i-1)%2==0) evenSum+=arr.get(i-1);
		}
		System.out.println("Sum of Even Numbers : "+evenSum);
	}
}
