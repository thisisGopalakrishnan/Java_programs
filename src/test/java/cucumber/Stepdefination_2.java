package cucumber;

import base.Base_Class;
import base.Excel_data;
import io.cucumber.java.en.Given;

public class Stepdefination_2 extends Base_Class{

	File_Context context;
	
	public Stepdefination_2(File_Context context) {
		this.context=context;
		
		
	}
	
	@Given("Hello")
	public void hello() {
		launch_browser("chrome");
	   System.out.println("Scenod Scenario executed");	
	   }
	
	
	@Given("excecuting background")
	public void excecuting_background() {
	  System.out.println("Background keyword has executed");
	}
}
