package chapter12.wrapper;

public class IntegerMain_01 {

	public static void main(String[] args) {
		
		
		// int : 기본형 | Integer : 참조형
		Integer i = new Integer(100); // int i = 100;
		
		Integer num = new Integer(100); // 참조형 변수 autoBoxing
		
		int iNum = num.intValue(); // unBoxing : 클래스(참조형) -> 기본형으로 바꿈 
		
		int jNum = 200;
		
		// 언박싱(Interger -> int)
		int sum = iNum+jNum;
		System.out.println(sum);
		int total = num.intValue()+jNum;
		System.out.println(total);
		
		// 오토박싱(int -> Integer)
		Integer x = jNum;// 오토박싱
		Integer y = Integer.valueOf(jNum);
		System.out.println(x);
		System.out.println(y);
	}

}
