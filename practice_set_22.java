// Check for Palindrome
public class practice_set_22 {
	public static void main(String[] args) {
		strPalindrome("racecar");
		numPalindrome(121);
	}
	
	// Palindrome for String
	public static void strPalindrome(String str) {
		String revStr = "";
		
		for(int i=str.length();i>0;i--) {
			revStr=revStr+str.charAt(i-1);
		}
		
		if(str.equals(revStr)) {
			System.out.println(str+" is Palindrome");
		}else {
			System.out.println(str+" is not Palindrome");
		}
	}
	
	// Palindrome for Integer	
	public static void numPalindrome(int num1) {
		int num=num1;
		int revNum=0;
		while(num1!=0) {
			int ld= num1 % 10;
			revNum=revNum*10+ld;
			num1=num1/10;
		}
		if(num==revNum) {
			System.out.println(num+" is Palindrome");
		}else {
			System.out.println(num+" is not Palindrome");
		}
	}
}
