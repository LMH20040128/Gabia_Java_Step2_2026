package chapter14.arrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class PersonManager {
	public void personMgr() {
		int select; 
		Person p;
		
		// Person 객체들만 저장할 ArrayList생성
		ArrayList<Person> personarr = new ArrayList<Person>();
		
		while(true) {
			System.out.print("(1)회원가입, (2)정보삭제,(3)정보검색,(4)종료:");
			
			Scanner scan = new Scanner(System.in);
			select = Integer.parseInt(scan.nextLine());
			
			switch (select) {
			case 1: {
				p = new Person();
				System.out.println("정보를 추가합니다 ");
				
				System.out.print("이름 : ");
				p.setName(scan.nextLine());
				
				System.out.print("나이 : ");
				p.setAge(Integer.parseInt(scan.nextLine()));
				
				System.out.print("전화번호 : ");
				p.setTel(scan.nextLine());
				
				personarr.add(p);
				System.out.println("회원가입 완료");
				
				break;
				
			}
			case 2: {
				System.out.println("정보를 삭제합니다.");
				System.out.println("삭제할 정보의 이름을 입력하세요");
				String delname = scan.nextLine();
				int check = 0;
				Iterator<Person> it = personarr.iterator();
			
				while(it.hasNext()) {
					Person info = it.next();
					if (info.getName().equals(delname)) {
						it.remove();
						System.out.println("삭제 완료");
						check++;
					}
				}
				if(check == 0) {
					System.out.println("이름을 찾지 못했습니다.");
				}
				
				break;
				
				
			}
			case 3: {
				System.out.println("---정보를 출력합니다--");
				System.out.println("등록인원은 " + personarr.size() + "명");
				Iterator<Person> it = personarr.iterator();
				while(it.hasNext()) {
					Person info = it.next();
					System.out.print("이름 : "+info.getName() + " ");
					System.out.print("나이 : "+info.getAge() + " ");
					System.out.print("전화번호 : "+info.getTel() + " \n");
				}
				break;
			}
			default:
				System.out.println("프로그램 종료");
				return;
			}
			
		}
		
	}

}
