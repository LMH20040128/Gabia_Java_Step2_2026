package chapter07;

public class Company {
	private static Company instance = new Company();
	
	// 객체생성 
	public Company() {
		// TODO Auto-generated constructor stub
	}
	
	public static Company getInstance() {
		if (instance == null) {
			instance = new Company();
		}
		return instance;
	}
}
