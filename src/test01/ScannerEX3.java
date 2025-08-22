package test01;

import java.util.Scanner;

public class ScannerEX3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("이름을 입력하세요.>>");
		String name = sc.next();
		
		System.out.println("나이를 입력하세요.>>");
		int age = sc.nextInt();
		
		System.out.println("성별을 입력하세요.>>");
		String gender = sc.next();
		
		System.out.println("연락처 입력하세요.>>");
		String pnum = sc.next();
		
		sc.nextLine();
		System.out.println("주소 입력하세요.>>");
		String addr = sc.nextLine();		
		
		System.out.println("이름 : " + name);
		System.out.println("나이 : " + age);
		System.out.println("성별 : " + gender);
		System.out.println("연락처 : " + pnum);
		System.out.println("주소 : " + addr);
		
		sc.close();

	}

}
