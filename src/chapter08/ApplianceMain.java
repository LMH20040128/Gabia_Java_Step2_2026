package chapter08;

public class ApplianceMain {

	public static void main(String[] args) {
		// 부모로 객체 선언 가능 
		Appliance tv = new TV("Samsung");
		tv.turnOn();
		
		Appliance washer = new Washer("LG");
		washer.turnOn();
		System.out.println("----------------");
		Appliance[] list = new Appliance[3];
		list[0] = new Washer("LG");
		list[1] = new TV("Samsung");
		list[2] = new Washer("Daewoo");
		
		System.out.println("----------------");
		for (Appliance a:list) {
			a.turnOff();
		}
	}

}
