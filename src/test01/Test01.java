package test01;

// 하나의 파일에는 여러개의 class가 들어갈 수 있음.
// public class 는 하나만
// public class 명과 .java 파일명은 같아야 
// 컴파일 되면 class 파일은 각자 생김
// public class 안에 main은 받드시 하나가 있어야. public static void main 으로 정의되어야

class A {
	void sum(int a, int b) {
		System.out.println(a+b);
	}
}

public class Test01 {
	int a;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Hello World");
		A a=new A();
		a.sum(1, 2);

	}

}
