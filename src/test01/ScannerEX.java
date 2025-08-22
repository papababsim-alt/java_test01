package test01;
//import java.util.Scaner; 직접 타이핑해도 되고

import java.util.Scanner;

public class ScannerEX {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);  // Scanner 뒤에 커서를 두고 ctrl+spacebar
		
		System.out.println("키보드로부터 데이터 입력");
		String name = sc.next();
		String city = sc.next();
		int age = sc.nextInt();
		double weight = sc.nextDouble();
		boolean single = sc.nextBoolean();
		
		sc.nextLine();    // 앞에서 입력한 엔터를 이 nextLine()이 받아서 이 다음부터는 주소 입력이 가능함
		System.out.println("키보드로부터 주소 입력");
		String addr = sc.nextLine();    // 앞에서 값을 받으면서 엔터를 먼저 쳤기 때문에 한줄 입력이 작동을 이미 해버려서 입력이 불가함. nextLine()을 맨마지막에 자료를 받을 때는 앞에 .nextLine()을 한 번 해주고 받으셔
		System.out.println("address : " + addr);
		
		System.out.println("name : " + name);
		System.out.println("city : " + city);
		System.out.println("age : " + age);
		System.out.println("weight : " + weight);
		System.out.println("single : " + single);
		
		sc.close();
		
	}

}
