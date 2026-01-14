package chapter09;

public class PhoneMain_04 {
	
	public static void main(String[] args) {
		// 추상 클래스이므로 객체생성 안됨 
		// Phone p = new Phone();
		
		SmartPhone smartPhone = new SmartPhone("김자바");
		
		System.out.println(smartPhone.owner + "님");
		smartPhone.turnOn();
		smartPhone.intersearch();
		smartPhone.turnOff();
	}
}
