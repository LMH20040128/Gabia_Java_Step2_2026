package chapter12.clone;

public class ObjectCloneMain_02 {

	public static void main(String[] args) throws CloneNotSupportedException{
		Circle cir = new Circle(10, 20, 30);
		Circle circopy = (Circle)cir.clone();
		
		System.out.println(cir);
		System.out.println(circopy);
		
		// hash 
		System.out.println(System.identityHashCode(cir));
		System.out.println(System.identityHashCode(circopy));
		
	}

}
