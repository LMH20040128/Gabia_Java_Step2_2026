package chapter09;

//추상 메서드가 있으면 클래스에도 abstract 해줘야됨 (추상 클래스)
public abstract class Computer {
	
	// 추상메서드 -> body가 없다 
	public abstract void display(); // 하위 클래스 구현부에서 구현하여 사용 
	
	public abstract void typing();
	
	
	
	// 일반메서드 
	public void trunOn() {
		System.out.println("전원을 켭니다.");
	}
	public void trunOff() {
		System.out.println("전원을 끕니다.");
	}
}
