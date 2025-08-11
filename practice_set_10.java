// 10. Count the Number of Vowels in a String
public class practice_set_10 {
	public static void main(String[] args) {
		String str="hello world";
		int count=0;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)=='a'||str.charAt(i)=='A'||str.charAt(i)=='e'||str.charAt(i)=='E'||str.charAt(i)=='i'
					||str.charAt(i)=='I'||str.charAt(i)=='o'||str.charAt(i)=='O'||str.charAt(i)=='u'||str.charAt(i)=='U') {
				count++;
			}
		}
		System.out.println("Number of Vowels is : "+count);
	}
}
