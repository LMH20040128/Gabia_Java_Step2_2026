package chapter14.treeset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableStudentMain_03 {

	public static void main(String[] args) {
		List<Student> students = new ArrayList<Student>();
		
		students.add(new Student("이명현", 100));
		students.add(new Student("김명현", 92));
		students.add(new Student("박명현", 17));
		
		Collections.sort(students);
		
		for (Student student : students) {
			System.out.println(student);
		}

	}

}
