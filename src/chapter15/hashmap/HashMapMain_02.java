package chapter15.hashmap;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class HashMapMain_02 {

	public static void main(String[] args) {
		
		Map<String, String> map = new HashMap<String, String>();
		
		// id : key | pwd : value 
		map.put("Spring", "1111"); // Spring:1111
		map.put("Summer", "2222");
		map.put("Fall", "3333");
		map.put("Winter", "4444");
		int count = 0;
		Scanner scan = new Scanner(System.in);
		
		while(true) {
			System.out.println("아이디와 비밀번호를 입력하세요!");
			System.out.print("아이디 : ");
			String id = scan.next();
			// 입력한 아이디의 존재 여부 
			if(map.containsKey(id)) {
				System.out.print("비밀번호 : ");
				String pw = scan.next();
				if (map.get(id).equals(pw)) {
					System.out.println("로그인 성공");
					break;
				}
				else if(count == 5) {
					System.out.println("나가");
					break;
				}
				else {
					System.out.println("비밀번호가 일치 하지 않습니다.");
					System.out.println((count+1)+"번 틀렸습니다. 5회 이상 틀리면 종료됩니다.");
					count++;
					continue;
				}
			}
			else {
				System.out.println("입력하신 아이디는 없습니다. 다시 입력하세요");
				continue;
			}
		}
		

	}

}
