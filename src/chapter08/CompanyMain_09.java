package chapter08;

public class CompanyMain_09 {

	public static void main(String[] args) {
		// Employee 객체 생성 후 메서드 사용 
		Employee emp = new Employee("이명현", 9000);
		emp.work();
		emp.getInfo();
		System.out.println();
		
		// Manager 객체 생성 후 메서드 사용 
		Manager manager = new Manager("삼명현", 20000, "마케팅");
		manager.work();
		manager.getInfo();
		manager.approveLeave("이명현");
		System.out.println();
		
		// 상속개념이 보이게 객체 생성 후 메서드 사용
		// Employee와 Manager의 교집합만 사용가능
		Employee emp2 = new Manager("사명현", 15000, "회계");
		emp2.work();
		emp2.getInfo();
		// emp2.approveLeave("이명현"); 컴파일 에러 
		// (객체의 주체 Employee 타입으로 간주) 
		
		

	}

}
