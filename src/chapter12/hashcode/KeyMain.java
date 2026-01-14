package chapter12.hashcode;

public class KeyMain {

	public static void main(String[] args) {
		
		Key hashkey1 = new Key(1);
		Key hashkey2 = new Key(1);
		
		// 물리적인 주소
		System.out.println(hashkey1);
		System.out.println(hashkey2);
		// int 
		if(hashkey1.equals(hashkey2)) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
		Key hashkey3 = new Key("이명현");
		Key hashkey4 = new Key("이명현");
		// String 
		if(hashkey3.name.equals("이명현")) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
		
		
	}

}
