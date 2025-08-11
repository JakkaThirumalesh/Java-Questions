
// count the digit
// sum of digit
public class practice_set_12 {
	public static void main(String[] args) {
		int num=6523;
		int count=0;
		int ld;
		int sum=0;
		while(num>0) {
			count++;
			ld=num%10;
			sum=sum+ld;
			num=num/10;
		}
		System.out.println(count);
		System.out.println(sum);
	}
}
