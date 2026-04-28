package stepsDefinitions;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.en.*;


/* public class Steps {
	
	WebDriver driver;
	
	@Given("the user is on the nopCommerce login page")
	public void the_user_is_on_the_nop_commerce_login_page() {
		
		/*ChromeOptions options=new ChromeOptions();
		options.addArguments("--incognito");
		driver=new ChromeDriver(options);
		
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	    driver.findElement(By.xpath("//a[normalize-space()='Log in']")).click();
	}

	@When("the user enters valid credentials \\(username: {string}, password: {string})")
	public void the_user_enters_valid_credentials_username_password(String user, String pwd) {
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys(user);
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(pwd);  
	}

	@When("the user clicks on login button")
	public void the_user_clicks_on_login_button() {
		driver.findElement(By.xpath("//button[normalize-space()='Log in']")).click();    
	}

	@Then("the user should be redircted to the My Account page")
	public void the_user_should_be_redircted_to_the_my_account_page() {
		boolean status=driver.findElement(By.xpath("//a[@class='ico-account']")).isDisplayed();
		Assert.assertEquals(status, true);  
	}

	@Then("the user should see a welcome message")
	public void the_user_should_see_a_welcome_message() {
	 boolean welcometext=driver.findElement(By.xpath("//h2[normalize-space()='Welcome to our store']")).isDisplayed();
	 Assert.assertEquals(welcometext, true);
	 driver.close();
	}

}*/
