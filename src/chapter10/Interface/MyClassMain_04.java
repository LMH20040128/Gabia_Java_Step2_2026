package chapter10.Interface;

public class MyClassMain_04 {

	public static void main(String[] args) {
		
		MyClass mClass = new MyClass();
		
		// X클래스 타입 
		X x = mClass;
		x.x();
		// Y클래스 타입 
		Y y = mClass;
		y.y();
		// MyInterFace클래스 타입 
		MyInterface i = mClass;
		i.myMethod();
		i.x();
		i.y();
	}

}
