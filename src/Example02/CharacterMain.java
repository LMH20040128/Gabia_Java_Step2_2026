package Example02;

import java.util.Scanner;



public class CharacterMain {
	
	public static int useSkill(Character obj, int atk) {
		return obj.attack(atk);
	}
	
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		Character[] character = {new Warrior(), new Mage()};
		
		System.out.print("기본공격력을 입력하세요 : ");
		int atk = scan.nextInt();
		
		for (Character ch : character) {
			System.out.println(ch.getClass().getSimpleName()+ "의 공격력은" + ch.attack(atk) + "입니다");
		}
		
		System.out.println();
		
		System.out.println( "전사의 스킬은" + useSkill(new Warrior(), atk) + "입니다");
		System.out.println( "마법사의 스킬은" + useSkill(new Mage(), atk) + "입니다");

	}

}
