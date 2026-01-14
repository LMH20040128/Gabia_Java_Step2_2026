package chapter11;

import java.util.Scanner;

public class EnumMain_08 {
	
	public enum Item{
		Start, Pause, Exit; // Start:0, Pause:1, Exit:2 -> static final 생략 
	}
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		while (true) {
			System.out.print("숫자를 입력하세요 [0:게임시작, 1: 일시정지, 2:게임종료] : ");
			int n = scan.nextInt(); // 0,1,2
			
			Item start = Item.Start; // start를 0로 정의
			Item Pause = Item.Pause; // Pause를 1로 정의
			Item Exit = Item.Exit; // Exit를 2로 정의
			
			if (n == start.ordinal()) {
				System.out.println("게임이 시작됨");
			}
			else if (n == Pause.ordinal()) {
				System.out.println("게임이 일시정지됨");
			}
			else if (n == Exit.ordinal()) {
				System.out.println("게임이 종료됨");
				return;
			}
			else {
				System.out.println("서비스 지원이 없는 번호입니다.");
			}

		}

	}

}
