package in.sp.task1;

import java.util.Scanner;

public class Circle {
	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter the radius:");
		int radius = obj.nextInt();
		final float pi = (22/7);
		float circle = (2*pi*radius);
		System.out.println("Circumference is: "+(int) circle);
		obj.close();
	}
}