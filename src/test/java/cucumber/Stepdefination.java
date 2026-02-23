package cucumber;

import java.io.IOException;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Ignore;

import base.Base_Class;
import base.Excel_data;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tesgNg.Excel_handling;

public class Stepdefination extends Base_Class {
	String a;
	String b;
	private Excel_data context;

	
	public Stepdefination(Excel_data context) {

		this.context = context;
	}

	@Given("I login with username {string} and password {string}")
	public void i_login_with_username_and_password(String username, String password)
			throws IOException, InterruptedException {
//	    System.out.println("Username: " + username + " | Password: " + password);
		launch_browser("chrome");
		Object[][] data = context.data_from_excel("C:\\Users\\gopal\\Downloads\\TestData.xlsx", "LoginData");

		String string2 = data[1][2].toString();

		for (int i = 0; i < data.length; i++) {

			String string = data[1][i].toString();
			System.out.println("Value from pico container " + string);

		}

		for (Object[] objects : data) {

			String string = objects[1].toString();
//			System.out.println("Value from pico container "+string);
		}

		Thread.sleep(5000);
	
		this.a = username;
		this.b = password;
		System.out.println("printing the value of a UserName " + a + " Password " + b);
//		 data = Excel_data.data("C:\\Users\\gopal\\Downloads\\TestData.xlsx", "LoginData");

		System.out.println("===== Excel Data Validation =====");

		String string = data[0][1].toString();
		System.out.println("Validation dataa " + string);
		for (Object[] obj : data) {

			String tc = obj[0].toString();
			String user = obj[1].toString();
			String pass = obj[2].toString();

			System.out.println(tc);
			System.out.println(user);
			System.out.println(pass);

		}

	}

	@When("testing")
	public void testing() throws IOException {
		System.out.println("When Executed Successfull");
		Object[][] data = context.data_from_excel("C:\\Users\\gopal\\Downloads\\TestData.xlsx", "LoginData");

		System.out.println("printing the value of a " + a);
		data[0][1].toString();
		data.toString();
	}

	@Then("closing the browser")
	public void closing_the_browser() {
		System.out.println("then Executed Successfull");
		System.out.println();
		System.out.println();
	}

}
