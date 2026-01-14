package chapter09;

public class Wizard extends GameCharacter{

	@Override
	protected void atack() {
		System.out.println("마법사가 공격을 하였습니다.");
		
	}

	@Override
	protected void useUItimate() {
		System.out.println("마법사가 파이어볼 사용");
	}
	
}
