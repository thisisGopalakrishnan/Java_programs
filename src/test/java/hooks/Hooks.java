package hooks;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Ignore;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

	
	
	
	@Before(order= 1)
	public void one() {
	
		System.out.println("before has been executed with setp one & Order 1");
		
	}
	@Before(order = 3)
	public void two() {
	
		System.out.println("before has been executed with step two & Order 3");
		
	}
	
	@Before(order = 2)
	public void three() {
	
		System.out.println("before has been executed with step three & Order 2");
		
	}
	
	@After(order =0)
	public  void first() {
		System.out.println("First @After Hooks & Order 0");
	}
	
	@After (order = 1)
	public void second() {
		System.out.println("Second @after Hooks & Order 1");

	}
	
}
