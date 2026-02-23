package training;

import org.apache.commons.math3.stat.descriptive.summary.Sum;

public class Polymorphism {
	/*
	 * method Overloading same method name but parameter diff and count of paramter
	 * diff
	 * 
	 * 
	 * Polymorphism means one interface and multiple implementations. In Java, it
	 * allows the same method or interface to behave differently based on the object
	 * that is calling it.
	 * 
	 * There are two types:
	 * 
	 * Compile-time polymorphism → achieved through method overloading. Example:
	 * Same method name, different parameter lists.
	 * 
	 * Runtime polymorphism → achieved through method overriding. Example: Parent
	 * class reference pointing to a child class object.
	 * 
	 * 
	 * 
	 * 
	 */
	public void add(int a, int b) {
		int c = a + b;
		System.out.println(c);
	}

	public void add(int a, double b) {
		int c = (int) (a + b);
		System.out.println(c);
	}

	public static void adding(double a, double b) {
		double c = a + b;
		System.out.println(c);
	}

	public static void main(String[] args) {
//		add(2,3.5);
	}
}

class B extends Polymorphism {

	@Override
	public void add(int a, int b) {
		// TODO Auto-generated method stub
		super.add(a, b);
	}

	@Override
	public void add(int a, double b) {
		// TODO Auto-generated method stub
		super.add(a, b);
	}

	public void sample() {
		System.out.println("method from child class");
	}

	public static void main(String[] args) {
		Polymorphism d = new B();

		Polymorphism f = new Polymorphism();
		f.adding(9, 3);

		B h = new B();

		d.add(10, 5);
		h.sample();

	}
}

class Overrriding extends Polymorphism {

	@Override
	public void add(int a, int b) {

		int c = a * b;
		System.out.println(c);
//		super.add(a, b);
	}

	public void Sum() {
		System.out.println("method belongs to class");
	}

//	public static void main(String[] args) {
//		Polymorphism a = new Overrriding();
//		Polymorphism b = new B();
//		a.add(2, 4);
//		b.add(6, 2);
//
//	}

	private static void test(Polymorphism a) {
		// TODO Auto-generated method stub

	}
}