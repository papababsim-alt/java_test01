package test01;

public class DoubleEX {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// double과 float
		float f1 = 0.1234f;
		double d1 = 0.1234;
		double d2 = 1000;
		//float f2 = 123456F;
		//long l1 = f2;   // cannot convert from float to long 에러 발생
		long l2 = 12345678;
		float f2 = l2;
		float f3 = 0f;
		
		System.out.println("f1 : " + f1);
		System.out.println("d1 : " + d1);
		System.out.println("d2 : " + d2);
		System.out.println("f2 : " + f2);
		System.out.println("f3 : " + f3);
		
		// boolean
		int a = 10;
		int b = 20;
		boolean b1 = a > b;
		System.out.println("b1 : " + b1);
		
		boolean b2 = a < b;
		System.out.println("b2 : " + b2);
		
		// 상수
		final int cnum = 10;
		final int cnum2;
		cnum2 = 20;
//		cnum = 50;  // The final local variable cnum cannot be assigned.
//		cnum2 = 30; // The final local variable cnum2 may already have been assigned
		System.out.println("cnum : " + cnum);
		System.out.println("cnum2 : " + cnum2);
		

	}

}
