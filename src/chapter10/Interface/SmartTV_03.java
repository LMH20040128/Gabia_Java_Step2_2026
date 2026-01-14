package chapter10.Interface;

public class SmartTV_03 {

	public static void main(String[] args) {
		
		SmartTelevision stv = new SmartTelevision();
		
		stv.turnOn();
		stv.setVolume(5);
		stv.search("naver.com");
		stv.turnOff();
		
		Remote re = stv;
		re.turnOn();
		re.setVolume(9);
		re.turnOff();
		// re.search("naver.com");
		
		Searchable se = stv;
		// se.turnOn();
		// se.setVolume(9);
		// se.turnOff();
		se.search("Google.com");
		

	}

}
