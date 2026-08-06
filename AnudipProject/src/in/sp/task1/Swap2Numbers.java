package in.sp.task1;

public class Swap2Numbers {
	public static void main(String[] args) {
		int a , b , c ;
		a = 10 ;
		b = 15;
		System.out.println("Before Swap Numbers");
		System.out.println("A is :"+a+" , B is :"+b);
		c=b;
		b=a;
		a=c;
		System.out.println("After the Swap numbers");
		System.out.println("A is :"+a+" , B is :"+b);
	}

}
