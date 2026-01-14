package chapter15.treemap;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapEmployeeMain_03 {

	public static void main(String[] args) {
		// TreeMap 객체
		TreeMap<Integer, Employee> employeeMap = new TreeMap<>();
		
		// 직원을 id를 키로 employeeMap에 객체 4명 추가 
		employeeMap.put(1001, new Employee("이사원", 31));
		employeeMap.put(1002, new Employee("김사원", 31));
		employeeMap.put(1003, new Employee("고사원", 31));
		employeeMap.put(1004, new Employee("박사원", 31));
		
		for (Map.Entry<Integer, Employee> entry : employeeMap.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}
		
		int empNum = 1002;
		System.out.println("\n" + empNum + "번의 사원의 정보 : " + employeeMap.get(empNum));
		

	}

}
