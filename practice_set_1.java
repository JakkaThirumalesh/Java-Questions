public class practice_set_1 {
	public static void main(String[] args) {
		String str = "DDUUUUDD";
		int level=0;
		int valley=0;
		int mountain=0;
		int steps=str.length();
		
		for(int i=0;i<steps;i++) {
			if(str.charAt(i)=='U') {
				if(level==0) {
					mountain++;
				}
				level++;
			}
			if(str.charAt(i)=='D') {
				if(level==0) {
					valley++;
				}
				level--;
			}
		}
		System.out.println("Mountain counts : "+mountain);
		System.out.println("Valley counts : "+valley);
	}
}
/*
String path="DDUUUUDDDDUU";
int level=0;
int valley=0;
int  mountain=0;
int steps=path.length();

for(int i=0;i<steps;i++)
{
	if(path.charAt(i)=='U')
	{
		if(level==0)
		{
			mountain++;
		}
		level++;
	}
if(path.charAt(i)=='D')
	{
		if(level==0)
		{
			valley++;
		}
		level--;
		
	}
}
System.out.println("valleys : "+valley);
System.out.println("Mountains : "+mountain);
*/