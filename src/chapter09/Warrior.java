package chapter09;

public class Warrior extends GameCharacter{

	@Override
	protected void atack() {
		System.out.println("전사가 공격하였습니다.");
		
	}

	@Override
	protected void useUItimate() {
		System.out.println("전사가 칼로 베기 사용");
	}

}
