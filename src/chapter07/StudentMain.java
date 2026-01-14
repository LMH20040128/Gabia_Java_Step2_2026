package chapter07;

public class StudentMain {

	public static void main(String[] args) {
		// studentLee에 이수정으로 설정후 serialNum과 StudentName 출력
		
		Student_03 studentLee = new Student_03();
		
		studentLee.setStudentName("이수정");
		
		System.out.println(studentLee.getStudentName() + " " + studentLee.getSerialNum());
		
		Student_03 studentKim = new Student_03();
		studentKim.setStudentName("김수정");
		System.out.println(studentKim.getStudentName() + " " + studentKim.getSerialNum());
		
		Student_03 studentPark = new Student_03();
		studentPark.setStudentName("박수정");
		System.out.println(studentPark.getStudentName() + " " + studentPark.getSerialNum());

	}

}
