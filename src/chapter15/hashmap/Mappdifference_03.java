package chapter15.hashmap;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Mappdifference_03 {

	public static void main(String[] args) {


		Map<String, String> hashMap = new HashMap<String, String>();
		
		hashMap.put("apple", "red");
		hashMap.put("banana", "yellow");
		hashMap.put("orange", "orange");
		hashMap.put("grape", "purple");
		
		// HashMap 출력(순서가 보장되지 않음)
		System.out.println("--------HashMap 출력--------");
		for(Map.Entry<String, String> entry:hashMap.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}
		
		Map<String, String> linkedMap = new LinkedHashMap<String, String>();
		
		linkedMap.put("apple", "red");
		linkedMap.put("banana", "yellow");
		linkedMap.put("orange", "orange");
		linkedMap.put("grape", "purple");
		
		// HashMap 출력(순서가 보장되지 않음)
		System.out.println("--------LinkedHashMap 출력--------");
		for(Map.Entry<String, String> entry:linkedMap.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}
	}

}
