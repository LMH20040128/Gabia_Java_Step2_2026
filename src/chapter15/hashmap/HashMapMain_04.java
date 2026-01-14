package chapter15.hashmap;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class HashMapMain_04 {
	public static void main(String[] args) {
		
		Map <String, Integer> inventory = Collections.synchronizedMap( new HashMap<>());
		
		// 상품명과 재고 수량을 키와 값으로 Hashtable에 추가 
		inventory.put("apple", 50);
		inventory.put("banana", 30);
		inventory.put("orange", 20);
		inventory.put("grape", 10);
		inventory.put("mango", 20);
		// 상품 재고 출력 
		System.out.println("------상품 재고 출력------");
		for(Map.Entry<String, Integer> entry:inventory.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue()+ "개");
		}
		
		// 특정 상품의 재고 확인 
		Scanner scan = new Scanner(System.in);
		System.out.print("\n재고를 확인할 상품명을 입력하세요: ");
		String product = scan.nextLine(); // 키 값 
		if(inventory.containsKey(product)) {
			System.out.println(product+"의 재고는 "+inventory.get(product)+"개 입니다.");
		}
		else {
			System.out.println(product + "라는 상품은 재고에 없음");
		}
		// 상품의 재고 업데이트
		System.out.print("\n재고를 업데이트할 상품명을 입력하세요: ");
		String updateProduct = scan.nextLine(); // Key
		if(inventory.containsKey(updateProduct)) {
			System.out.print("추가할 수량을 입력하세요 : ");
			int addQuantity = scan.nextInt(); // value(50)
			inventory.put(updateProduct, inventory.get(updateProduct) + addQuantity);
			System.out.println(updateProduct+ " 의 재고는 현재 " + inventory.get(updateProduct) +"개 입니다.");
		}
		else {
			System.out.print("해당 상품은 재고에 없습니다.");
			System.out.print("새로운 상품의 수량을 입력하세요 : ");
			int addNewQuantity = scan.nextInt(); // value(50)
			inventory.put(updateProduct, addNewQuantity);
			System.out.println(updateProduct+ " 의 재고는 현재 " + inventory.get(updateProduct) +"개 입니다.");
		}
	}
}
