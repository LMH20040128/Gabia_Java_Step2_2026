package chapter09;

public class GameMain_06 {
	public static void main(String[] args) {
		System.out.println("====전사 전투====");
		method(new Warrior());
		System.out.println();
		System.out.println("====마법사 전투====");
		method(new Wizard());
	}
	public static void method(GameCharacter game) {
		game.fight();
	}
}

