package chapter14.hashset;

import java.util.Scanner;

public class SolDeskMemberMain {

	public static void main(String[] args) {
		// SolDeskMember의 객체가 추가 될 수 있는 HashSet이 생성됨 
		SolDeskMemberManager manager = new SolDeskMemberManager();
		Scanner scan = new Scanner(System.in);
		// 회원가입할때 필요한 정보 저장 
		SolDeskMember member1 = new SolDeskMember(1001, "이명현");
		SolDeskMember member2 = new SolDeskMember(1002, "삼명현");
		SolDeskMember member3 = new SolDeskMember(1003, "사명현");
		SolDeskMember member4 = new SolDeskMember(1004, "오명현");
		
		manager.addMember(member1);
		manager.addMember(member2);
		manager.addMember(member3);
		manager.addMember(member4);
		manager.addMember(new SolDeskMember(1001, "이명현"));
		System.out.println("--------전체회원목록--------");
		manager.showAllMember();
	
		
		System.out.println("아이디와 이름을 입력");
		int a = Integer.parseInt(scan.nextLine());
		String b = scan.nextLine();
		manager.addMember(new SolDeskMember(a,b));
	}

}
