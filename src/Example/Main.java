package Example;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.print("1번 정수를 입력하세요 : ");
		int num1 = scan.nextInt();
		System.out.print("2번 정수를 입력하세요 : ");
		int num2 = scan.nextInt();
		
		/*Example ex1 = new CalPlus();
		Example ex2 = new CalMinus();
		System.out.println("CalPlus : "+ex1.getResult(num1, num2));
		System.out.println("CalMinus : "+ex2.getResult(num1, num2));
		*/
		Example[] calculators = { new CalPlus(), new CalMinus() };
		/*
		for (int i=0; i<calculators.length; i++) {
			if (i==0) {
				System.out.println("CalPlus : "+calculators[i].getResult(num1, num2));
			}
			else {
				System.out.println("CalMinus : "+calculators[i].getResult(num1, num2));
			}
		}
		*/
		for (Example ca : calculators) {
			System.out.println(ca.getClass().getSimpleName()+" : "+ca.getResult(num1, num2));
		}
		
		// 메서드 활용 1
		int plus = calc(new CalPlus(),num1,num2);
		System.out.println("두수의 합 : " + plus);
		
		int minus = calc(new CalMinus(),num1,num2);
		System.out.println("두수의 차 : " + minus);
		
		// 메서드 활용 2
		System.out.println("두수의 합 : " + calc(new CalPlus(),num1,num2));
		System.out.println("두수의 차 : " + calc(new CalMinus(),num1,num2));
	}
	public static int calc(Example obj, int num1 , int num2) {
		return obj.getResult(num1, num2);
	}

}
