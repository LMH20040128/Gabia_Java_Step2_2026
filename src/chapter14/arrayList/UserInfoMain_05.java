package chapter14.arrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class UserInfoMain_05 {
	public static void main(String[] args) {
		
		ArrayList<UserInfo> arr = new ArrayList<UserInfo>();
		UserInfo u;
		Scanner scan = new Scanner(System.in);
		while (true) {
			u = new UserInfo();
			System.out.print("아이디 생성(exit 입력시 종료) : ");
			u.setId(scan.nextLine());
			if (u.getId().toLowerCase().equals("exit")) {
				System.out.println("프로그램이 종료됩니다.");
				return;
			}
			else {
				System.out.print("패스워드 입력 : ");
				u.setPwd(Integer.parseInt(scan.nextLine()));
				System.out.println(u.getId());
				System.out.println(u.getPwd());
				arr.add(u);
			}	
		}
		
	}
}
