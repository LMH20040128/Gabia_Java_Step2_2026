package chapter14.hashset;

import java.util.HashSet;
import java.util.Set;

public class SolDeskMemberManager {
	// HashSet 공간을 이용해 멤버정보를 관리
	private Set<SolDeskMember> members;
	
	public SolDeskMemberManager() {
		members = new HashSet<SolDeskMember>();
	}
	// 회원가입
	public void addMember(SolDeskMember member) {
		if(members.add(member)) {
			System.out.println(member.getMemberId()+"님이 회원가입 완료");
		}
		else {
			System.out.println(member.getMemberId()+"님은(는) 이미 존재하는 아이디입니다.");
		}
	} 
	// 출력
	public void showAllMember() {
		for (SolDeskMember member : members) {
			System.out.println(member);
		}
	}
}
