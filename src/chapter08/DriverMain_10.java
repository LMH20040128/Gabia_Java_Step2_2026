package chapter08;

public class DriverMain_10 {

	public static void main(String[] args) {
		Driver driver = new Driver();
		/* 이렇게도 됨 자바8 이전 
		Vehicle ve = new Bus();
		driver.driver(ve);
		
		Vehicle ve1 = new Taxi();
		driver.driver(ve1);
		*/
		
		driver.driver(new Bus());
		driver.driver(new Taxi());
		
	}
}
