import java.util.Scanner;
// Factorial 
public class practice_set_4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt(), fact=1;
		for(int i=2;i<=n;i++) fact*=i;
		System.out.println("Factorial : "+fact);
		sc.close();
	}
}
