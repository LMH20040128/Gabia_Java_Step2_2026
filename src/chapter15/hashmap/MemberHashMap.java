package chapter15.hashmap;

import java.util.HashMap;
import java.util.Map;

public class MemberHashMap {
	private HashMap<Integer, String> hashMap;
	
	public MemberHashMap() {
		hashMap = new HashMap<>(); 
	}
	
	public void addMember(Member member) {
		hashMap.put(member.memberId(), member.memberName());
	}
	
	public void removeMember(int num) {
		if (hashMap.containsKey(num)) {
			hashMap.remove(num);
		}
		else {
			System.out.println("없는 ID 입니다.");
		}
	}
	public void showAllMember() {
		for(Map.Entry<Integer, String> entry :hashMap.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}
	}
} 
