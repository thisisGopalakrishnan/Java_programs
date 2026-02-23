				package training;
				
				public class Constructor {
					int g = 10;
				
					Constructor() {
						System.out.println("default from Parent constrctor ");
					}
				
					Constructor(int a, int b) {
						int c = a + b;
						System.out.println("parameterized constrcutor from parent class " + c);
					}
				
					public void Constructoro(int a, String b) {
				
						String c = a + b;
						System.out.println("parameterized constrcutor from parent class " + c);
				//		int d = 1;
				//		String e = String.valueOf(d);
				//		System.out.println(e);
				
					}
				
					public static void main(String[] args) {
				
				//		Constructor a = new Constructor(1,6);
				
					}
				
				}
				
				abstract class Abs {
				
					/*
					 * An abstract class can have a constructor.
					 * 
					 * A constructor cannot be abstract because:
					 * 
					 * An abstract method has no body
					 * 
					 * A constructor must have a body to initialize the object
					 * 
					 * Abstract methods are allowed in an abstract class — that is the whole purpose
					 * of abstraction.
					 * 
					 * When you create an object of a child class, the abstract class constructor is
					 * automatically called first.
					 * 
					 * You never create an object of the abstract class directly.
					 */
				
					abstract public void Abs();
					
					public  Abs() {
						
						System.out.println("Constrctor from abstract class parent constrctor");
					};
						
				
				
					public static void main(String[] args) {
						childclass a = new childclass();
						a.divide();
				
					}
				
				}
				
				class childclass extends Abs {
					/*
					 * parent constrcutor must have deafault constructor so that parent constructor
					 * execute first and child class execute if panrent dont have constrcutor in
					 * child class must have constrctor
					 */
				
				//	childclass(){
				//		super(1, 8);
				//		super.Constructoro(78, "  called the parent method using super keyword");
				//		System.out.println("Child class default constrctor");
				//		
				//	}
					public void divide() {
				
						System.out.println("Child class method divide");
					}
				
					@Override
					public void Abs() {
						System.out.println("Hello constrctor from over ride");
				
					}
				
					public static void main(String[] args) {
				//		childclass a = new childclass();
				//		a.divide();
				
						Abs c = new childclass();
				
						c.Abs();
				
					}
				
				}
