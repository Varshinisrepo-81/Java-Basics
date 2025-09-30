package main;



abstract class A {
	String a;
	A(String a) {
		this.a = a;
	}
	abstract void Engine(); 
	
	void display() {  // concrete method
		System.out.println(a);
	}
}
class B extends A{
	B(String a) {
		super(a);
	}
	void Engine() {
		System.out.println("Class-B");
	}
}
public class Abstraction {
	public static void main(String[] args) {
		B obj = new B("Class-A");
		obj.Engine();
		obj.display();
	}
}
