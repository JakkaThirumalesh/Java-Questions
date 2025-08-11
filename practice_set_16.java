//3.Check if a Number is Prime
public class practice_set_16 {
	public static void main(String[] args) {
		int num = 11;
		
		boolean isPrime = true;
		
		if(num<=1) {
			isPrime=false;
		}else if(num==2) {
			isPrime=true;
		}else {
			for(int i=3;i<=num/2;i++) {
				if(num%i==0) {
					isPrime=false;
					break;
				}
			}
		}
		if(isPrime) {
			System.out.println(num+" is Prime");
		}else {
			System.out.println(num+" is not Prime");
		}
	}
}
