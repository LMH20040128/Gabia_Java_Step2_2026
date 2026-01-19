package chapter18.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamOperationMain_02 {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("Sophia", "Emma", "Olivia", "Isabella", "Mia");
		
		Stream<String> stream =  list.stream();
		// 중간연산 sorted() 수행후 최종연산
		stream.sorted().forEach(System.out::println);
		
		// 한번 사용한 스트림은 재사용이 불가함 
		// stream.filter(s -> s.contains("m")).forEach(System.out::println);
		System.out.println("m or M 이 들어간 이름 출력");
		Stream<String> stream2 =  list.stream();
		stream2.filter(s -> s.contains("m")).forEach(System.out::println);
		list.stream().filter(s -> s.toUpperCase() .contains("m")).forEach(System.out::println);
		System.out.println("5글자 이상인 이름 출력");
		list.stream().filter(s -> s.length() >= 5).forEach(System.out::println);
		
		// --------------------------------------------------------------
		int arr[] = { 39, 58, 88, 56, 77, 99, 23 };
		
		// 오름차순후 정렬출력 
		System.out.println("오름차순");
		Arrays.stream(arr).sorted().forEach(System.out::println);
		
		// 짝수 출력 
		System.out.println("짝수 출력");
		Arrays.stream(arr).filter(a -> a%2==0).forEach((a) -> System.out.print(a+" "));
		
		// 배수 2와 3의 배수가 이닌 숫자만 
		System.out.println("\n2와 3의 배수가 아닌 숫자");
		Arrays.stream(arr).filter(a -> a%2!=0 && a%3!=0).forEach((a) -> System.out.print(a+" "));
		
		
		// 배수 출력 
	}

}
