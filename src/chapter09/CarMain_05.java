package chapter09;

public class CarMain_05 {

	public static void main(String[] args) {
		method(new AICar());
		System.out.println("=======================");
		method(new ManualCar());
	}
	public static void method(Car car) {
		car.run();
	}

}
