package chapter08;

public class StudentMain {

	public static void main(String[] args) {
		// Student std = new Student("이명현", "010-2460-8245", 1);
		
		Student std = new Student(null, null, 0);
		
		std.name = "이명현";
		std.phone = "010-246-8245";
		std.studentNo = 202263052;
		System.out.println(std.name);
		System.out.println(std.phone);
		System.out.println(std.studentNo);

	}

}
