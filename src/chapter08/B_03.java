package chapter08;

public class B_03 {
	
	public void method() {
		A_03 a = new A_03();
		a.field = "value";
		a.method();
	}
	
	public static void main(String[] args) {
		B_03 b = new B_03();
		b.method();
	}

}
