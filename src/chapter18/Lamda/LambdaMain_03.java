package chapter18.Lamda;

import java.util.function.BiFunction;

public class LambdaMain_03 {

	public static void main(String[] args) {
		
		// 두 개의 인자를 받아서 합 리턴 
		BiFunction<Integer, Integer, Integer> f1 = (x, y) -> x + y;
		System.out.println("15와 25의 합은 : " + f1.apply(15, 25));

		// 두개의 String을 받아서 하나의 문자열로 합하여 리턴 
		BiFunction<String, String, String> f2 = (s1 , s2) ->s1.concat(s2);
		System.out.println(f2.apply("람다", "식"));
		
		// 두개 
	}

}
