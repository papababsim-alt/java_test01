package test01;

import java.util.Scanner;

public class ScannerEX2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
//		String s1 = 'A';
//		char ch=s1.charAt(0);
//		System.out.println(ch);
		
		System.out.println("영문을 입력하세요.");
		String str = sc.next();
		System.out.println("입력한 영문 : " + str);
		int strlength = str.length();
		
		for (int i = 0; i < strlength; i++) {
			int strint = (int)str.charAt(i);
			if  ((strint >= 65) && (strint < 91)) {
				int slnum = strint + 32;
				System.out.print((char)slnum);
			}
				else if ((strint >= 97) && (strint < 123)) {
					int llnum = strint - 32;
					System.out.print((char)llnum);
				}
		
		}
		sc.close();
 
	}

}
