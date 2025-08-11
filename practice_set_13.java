
// see all last digit are same or not 
public class practice_set_13 {
	public static void main(String[] args) {
		int num1 = 316;
		int num2 = 233;
		int num3 = 346;
		
		int ld1=num1%10;
		int ld2=num2%10;
		int ld3=num3%10;
		
		if(ld1==ld2 && ld1==ld3) {
			System.out.println("all last digit are same");
		}else {
			System.out.println("not same");
		}
	}
}
