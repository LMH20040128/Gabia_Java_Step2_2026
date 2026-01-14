package chapter10.MultiInterface;

import java.util.Scanner;

public class SchedulerMain_01 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		while (true) {
			System.out.println();
			System.out.println("R or r : 한명씩 차례로 할당");
			System.out.println("L or l : 쉬고 있거나 대기가 가장 적은 상담원에게 할당");
			System.out.println("P or p : 업무 skill 값이 높은 상담원에게 할당");
			System.out.println("S or s : 종료");
			System.out.print("전화 상담 방식을 선택하세요 : ");
			
			char input = scan.next().toUpperCase().charAt(0);
			
			
			if (input == 'R') {
				method(new RoundRobin());
			}
			else if (input == 'L') {
				method(new LeastJob());
			}
			else if (input == 'P') {
				method(new PriirityAllocation());
			}
			else if (input == 'S') {
				break;
			}
			else {
				System.out.println("지원하지 않는 서비스 입니다");
			}
		}
		System.out.println("시스템 종료");
	}
	public static void method(Scheduler sc) { 
		sc.getNextCall();
		sc.sendCallToAgent();
	}
}
