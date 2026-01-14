package chapter14.treeset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparatorEmployeeMain_04 {

	public static void main(String[] args) {
		
		List<Employee> emp = new ArrayList<Employee>();
		
		emp.add(new Employee("B", 23));
		emp.add(new Employee("A", 29));
		emp.add(new Employee("C", 26));
		Collections.sort(emp, new NameComparator());
		
		for (Employee emp2 : emp) {
			System.out.println(emp2);
		}
		Collections.sort(emp, new AgeComparator());
		
		// 나이
		for (Employee emp2 : emp) {
			System.out.println(emp2);
		}
		
	}
}
