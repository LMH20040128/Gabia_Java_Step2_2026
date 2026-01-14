package chapter08;

public class C_03 extends A_03{
	public C_03() {
		super(); // A 클래스의 생성자 
		this.field = "value";
		this.method();
	}
	public static void main(String[] args) {
		C_03 c = new C_03(); // 자식 
		c.method(); // 부모 
	}
}
