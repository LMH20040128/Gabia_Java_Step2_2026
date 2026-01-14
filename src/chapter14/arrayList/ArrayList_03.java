package chapter14.arrayList;

import java.util.ArrayList;
import java.util.Iterator;


public class ArrayList_03 {
	
	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<String>();
		list.add("지건우");
		list.add("김태완");
		list.add("이연승");
		list.add("김자월");
		list.add("김청우");
		list.add("김민석");
		
		System.out.println("아이돌팀 전체 : " +list);
		System.out.println("------------------------------");
		
		// 반복자 Iterator for문보다 성능이 좋음
		Iterator<String> idol = list.iterator();
		while(idol.hasNext()) {
			String v= idol.next();
			System.out.println(v);
		}
		
	}
}
