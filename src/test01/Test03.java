package test01;

public class Test03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char ch = 'A';
		System.out.println(ch);
		int chNum = ch;
		System.out.println(chNum);
		char ch2 = (char)chNum;
		System.out.println(ch2);
				
		
		int a = 1234567890;
		long b = 12345678900L;
		
		String s1;   // 문자열 선언
		s1 = "aksdfjakdkj";
		// 정수형, 실수형, 논리형은 최대 크기의 저장공간이 정해져있음. 따라서 stack에 저장됨. 기본형 변수
		// but 문자형은 최대 길이를 모르기 때문에 stack에는 Heap의 위치를 4바이트로 저장하고 실제 문자열은 Heap에 저장. 레퍼런스형 변수
		
		int aa=0b00000000000000000000000000000101;
		int bb=0B11111111111111111111111111111011;   //bb는 aa의 보수에 1을 더한 값이 양수에 해당하는 음수(5의 음수는 -5)
		
		System.out.println(aa);
		System.out.println(bb);
		System.out.println(aa+bb);
		
		int java_student;  //단어끼리 연결할 때 모두 소문자로 하고 _로 연결
		int javaStudent;   //단어끼리 연결할 때 첫단어는 소문자로 두번째 단어부터는 첫글자를 대문자로
		
		int num=10;
		int bNum=0B1010;
		int oNum=012;
		int hNum=0XA;
		System.out.println(num);
		System.out.println(bNum);
		System.out.println(oNum);
		System.out.println(hNum);

	}

}
