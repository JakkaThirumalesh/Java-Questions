
// square and sum 

public class practice_set_14 {
	public static void main(String[] args) {
		int num = 342; // 9 + 16 + 4 = 29
		int sum=0;
		while(num>0) {
			int ld = num%10;
//			sum=sum+(ld*ld);
			sum+=Math.pow(ld, 2);
			num=num/10;
		}
		System.out.println(sum);
	}
}
