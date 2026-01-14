package chapter07;

import java.util.Scanner;

public class Tour_04{
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("관광객 수 : ");
		int n = scan.nextInt();
		
		// 초기화를 통해서 참조메모리 참조 (Guide의 객체 갯수)
		Guide guide = new Guide(n);
		// 입력한 n = 5; 
		// guide.guest[0]~guide.guest[4]
		
		System.out.println();
		// 이름 성별 
		for (int i = 0; i<n; i++) {
			System.out.println((i+1)+"번 관광객 등록 ");
			System.out.print("이름을 입력하세요 : ");
			guide.guest[i].setName(scan.next());
			System.out.print("성별을 입력하세요 : ");
			guide.guest[i].setGender(scan.next());
		}
		
		System.out.println();
		
		//while 
		while(true) {
			System.out.println("1. 관광객 정보");
			System.out.println("2. 목적지 변경");
			System.out.println("3. 종료");
			System.out.print("선택>> ");
			
			int select = scan.nextInt();
			
			if (select == 1) {
				for (int i = 0; i<n; i++) {
					System.out.println("목적지는 "+ Guide.getPoint());
					System.out.println("성함은 " + guide.guest[i].getName());
					System.out.println("성별은 " + guide.guest[i].getGender()+" 입니다.");
					System.out.println("================");
				}
			}
			
			else if (select == 2) {
				System.out.print("변경할 목적지를 입력해주세요 : ");
				Guide.setPoint(scan.next());
				System.out.println("목적지가 " + Guide.getPoint() + "(으)로 변경되었습니다.");
			}
			
			else if (select == 3){
				break;
			}
			else {
				System.out.println("잘못입력하셧습니다.");
			}
		}
		System.out.println("프로그램 종료");
	}

}
