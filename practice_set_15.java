// armstrong number
public class practice_set_15 {
	public static void main(String[] args) {
		int num = 153;
		int copy=num;
		int sum=0;
		while(num>0) {
			int ld=num%10;
			sum+=Math.pow(ld, 3);
			num/=10;
		}
		if(copy==sum) System.out.println(copy+" is Arm Strong Number.");
		else System.out.println(copy+" is Not Arm Strong Number.");
	}
}
