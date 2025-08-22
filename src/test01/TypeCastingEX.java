package test01;

public class TypeCastingEX {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 형 변환
		byte b = 10;
		short s = 20;
		int i = 30;
		long l = 40;
		float f = 3.5f;
		double d = 3.5;
		char ch = 'A';
		//i = b;  // 묵시적 형 변환, 더 적은 범위의 변수형은 더 큰 범위의 변수형으로는 변환
		b = (byte)i; // 명시적 형 변환
		
		System.out.println("(i + f) :" + (i+f));
		System.out.println("i + f :" + i+f);
		System.out.println(i+f);
		System.out.println("ch + b :" + ch+b);
//		System.out.println("int(ch)+i :" + int(ch)+i);
		System.out.println("ch+i :" + (ch+i));
		System.out.println("(char)(ch+i) :" + (char)(ch+i));
		System.out.println("(char)(ch+i) :" + (char)ch+i);

	}

}
