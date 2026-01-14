package chapter09;

public class AnimalMain_02 {

	public static void main(String[] args) {
		
		AnimalSound(new Dog());
		AnimalSound(new Cat());

	}
	
	
	public static void AnimalSound(Animal animal) {
		animal.sound();
	}

}
