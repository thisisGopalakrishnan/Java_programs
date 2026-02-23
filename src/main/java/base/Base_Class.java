package base;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base_Class {
	public static WebDriver drive1;
	
	protected static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	
	public static void setDriver(WebDriver Driver) {
		driver.set(Driver);
	}
	public static WebDriver getdriver() {
		
		return driver.get();		
	}
	
	public static void launch_browser(String browsername) {
		WebDriver Driver = null;
		if (browsername.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			Driver= new ChromeDriver();	
		} else if (browsername.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver", "C:\\Users\\gopal\\Downloads\\edgedriver_win64\\msedgedriver.exe");
			Driver = new EdgeDriver();
//			WebDriverManager.edgedriver().setup();
//			Driver = new EdgeDriver();
		}else if (browsername.equalsIgnoreCase("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			Driver = new FirefoxDriver();
		}
		
		Driver.manage().window().maximize();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		setDriver(Driver);
		
	}
	
	public static void url(String url) {
		getdriver().get(url);
	}

	public static void click(WebElement click) {
		((JavascriptExecutor) getdriver()).executeScript("arguments[0].click;", click);
	}

	public static void scroll() {
		JavascriptExecutor js = (JavascriptExecutor) getdriver();
		js.executeScript("window.scrollby(0,1000)", "");
	}
	
	public static void scroll_down() throws InterruptedException {
		((JavascriptExecutor) getdriver()).executeScript("window.scrollTo(0, 0);");
		JavascriptExecutor js = (JavascriptExecutor) getdriver();
//		 Scroll to top
		js.executeScript("window.scrollTo(0, 0);");
		Thread.sleep(2000); // allow time for page to settle

	}

	public static void robotclass() throws AWTException {
		Robot robot = new Robot();
	}

	private void selectbyindex(WebElement element, WebDriver getDriver, int index) {
		Select select = new Select(element);
		select.selectByIndex(index);
	}

	public static String Screenshot() throws IOException, WebDriverException {
		WebDriver driver = getdriver();
		if (driver==null) {
			System.out.println("Web driver is null cannot take screen shot");
		}else {
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmssSSS").format(new Date());
		File s = ((TakesScreenshot) getdriver()).getScreenshotAs(OutputType.FILE);
		
		Files.copy(s, new File("\\D:\\Screenshots\\" + timestamp + ".jpeg"));
		
		}
		String path = System.getProperty("user.dir")+ "\\D:\\Screenshots\\.jpeg";
		return path;
	}
	public static void elementwaitclicable(WebElement Element) {
		WebDriverWait wait = new WebDriverWait(getdriver(), Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(Element));
	}
	public static void elementwaitvisible(WebElement Element) {
		WebDriverWait wait = new WebDriverWait(getdriver(), Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(Element));
	}
	public static void elementwaitvisible(By locatr) {
		WebDriverWait wait = new WebDriverWait(getdriver(), Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locatr));
	}
	public static void timeStampp() {
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmssSSS").format(new Date());
	}
	public static void date_time_selection (String exp,WebElement datepicker,WebElement month_year,WebElement next_button,WebElement date) throws IOException {

//		launch_browser("chrome");
//
//		url("https://testautomationpractice.blogspot.com/");

		datepicker = getdriver().findElement(By.xpath("//input[@id='datepicker']"));
		
		datepicker.click();

		 month_year = getdriver().findElement(By.xpath("//div[@class= 'ui-datepicker-title']"));
		String current_date = month_year.getText();
		System.out.println(current_date);
//		String exp = "June 2034";

		String d = "";

		while (true) {

			if (!current_date.equalsIgnoreCase(exp)) {

				next_button = getdriver().findElement(By.xpath("//span[text()='Next']"));
				next_button.click();
				d = getdriver().findElement(By.xpath("//div[@class= 'ui-datepicker-title']")).getText();
				if (d.equalsIgnoreCase(exp)) {
					date = getdriver().findElement(By.xpath("//a[text()='17']"));
					date.click();
					System.out.println("June 17 2034 selected");
					break;

				}

			}

		}

	}

}
