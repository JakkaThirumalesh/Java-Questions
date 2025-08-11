
public class practice_set_2 {
	public static void main(String[] args) {
		String first = "The sky is Blue";
		String second = "The sky is Bright";
		int maxLen = 0;
		String uniqueStr1="";
		String uniqueStr2="";
		if(first.length()>second.length()) {
			maxLen=first.length();
		}else {
			maxLen=second.length();
		}
		for(int i=0;i<first.length();i++) {
			if(first.charAt(i)!=second.charAt(i)) {
				uniqueStr1=uniqueStr1+first.charAt(i-1);
				uniqueStr2=uniqueStr2+second.charAt(i-1);
			}
		}
		System.out.println(uniqueStr1);
		System.out.println(uniqueStr2);
		
		
	}
}
