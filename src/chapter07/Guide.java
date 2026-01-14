package chapter07;

import java.util.Scanner;

public class Guide {
	// 멤버 변수 
	static String point;
	// 선언만 해둠 
	Guest[] guest; // String[] str = new String[5];
 	Scanner scan;
	
 	// 생성자 
 	public Guide(int n) {
 		// 목적지 
 		point = "발리";
 		// 관광객 수 만큼 메모리 참조공간 확보 
 		guest = new Guest[n]; // 초기값 : null ;
 		// null 대신 객체 선언 
 		for (int i=0; i<n; i++) {
 			// guest 배열에 0~n까지 숫자 넣기 
 			guest[i] = new Guest();
 		}
 	}
 	public static String getPoint() {
 		return point;
 	}
	public static void setPoint(String point) {
		Guide.point = point;
	}
	
}
