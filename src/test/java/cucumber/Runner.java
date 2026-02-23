package cucumber;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Ignore;

import io.cucumber.java.Scenario;
import io.cucumber.testng.AbstractTestNGCucumberTests;


@io.cucumber.testng.CucumberOptions(
	    features = "src/test/resources/Excel_comparision.feature",
	    glue = {"cucumber","hooks"},
	    plugin = {
	                                // shows steps & System.out.println in console
	        "html:Reports/cucumber-report.html"
	    },
	    monochrome = true,
	    dryRun = false
	)
	public class Runner extends AbstractTestNGCucumberTests {
	@BeforeSuite
	public void beforesuite() {
	
		System.out.println("@Before SUITE Executed");

	}
	
	@BeforeMethod
	private void checking() {
		System.out.println("@BEFORE MATHOD RUNNING");

	}
	    @Override
	    @DataProvider(parallel = true)
	    public Object[][] scenarios() {
	        return super.scenarios();
	    }
	
	}
