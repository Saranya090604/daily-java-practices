package in.sp.task1;
import java.util.Scanner;
public class DataTypeExample {
	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter the byte Data Type :");
		byte by = obj.nextByte();
		System.out.println("Enter the Short Data Type :");
		short sh = obj.nextShort();
		System.out.println("Enter the Integer data type:");
		int in = obj.nextInt();
		System.out.println("Enter the Long data type");
		long lo = obj.nextLong();
		System.out.println("Enter the Float data type:");
		float fl = obj.nextFloat();
		System.out.println("Ente the Double data type:");
		double dou = obj.nextDouble();
		System.out.println("Ener the Character data type:");
		char ch = obj.next().charAt(0);
		System.out.println("Entet the Boolean data type:");
		boolean bl = obj.hasNext();
		System.out.println("Byte value is : "+by+" Short value is : "+sh+" Integer value is : "+in+" Long value is: "
		+lo+" Float value is : "+fl+" double value is : "+dou+" Character value is :"+ch+" Boolean value is:"+bl);
		obj.close();
	}
}
