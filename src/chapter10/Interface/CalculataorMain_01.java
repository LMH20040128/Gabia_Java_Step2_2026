package chapter10.Interface;

public class CalculataorMain_01 {

	public static void main(String[] args) {
		int num1 = 10;
		int num2 = 5;
		
		Calc cal = new CompleteCalc2();
		System.out.println("----default Method----");
		cal.description();
		System.out.println();
		
		System.out.println("----static Method----");
		int[] arr = { 1, 2, 3, 4, 5 };
		System.out.println("1~5까지의 합: " + Calc.total(arr)); // 정적 메서드 호출
		System.out.println();
		
		System.out.println("----interface Method----");
		System.out.println("num1 + num2: " + cal.add(num1, num2));
		System.out.println("num1 - num2: " + cal.substaract(num1, num2));
		System.out.println("num1 X num2: " + cal.time(num1, num2));
		System.out.println("num1 / num2: " + cal.divide(num1, num2));
		System.out.println();
		
		CompleteCalc2 cal2 = new CompleteCalc2();
		cal2.showInfo();            
	
	}

}
