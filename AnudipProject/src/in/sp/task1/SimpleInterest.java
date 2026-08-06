package in.sp.task1;
import java.util.Scanner;
public class SimpleInterest {
	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter the Principle :");
		int principle = obj.nextInt();
		System.out.println("Enter the Interest :");
		short interest = obj.nextShort();
		System.out.println("Enter the Time:");
		float time = obj.nextFloat();
		long si =(long) (principle*interest*time) / 100;
		System.out.println("The Simple Interest is : "+si);
		obj.close();
	}
}