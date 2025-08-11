// 1.Reverse a String

public class practice_set_17 {
	public static void main(String[] args) {
		String str = "Hello World";
		String StrRev = "";
		for(int i=str.length();i>0;i--) {
			StrRev=StrRev+str.charAt(i-1);
		}
		System.out.println(StrRev);
	}
}
