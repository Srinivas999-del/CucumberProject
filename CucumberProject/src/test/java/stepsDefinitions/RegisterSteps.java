package stepsDefinitions;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.en.*;
import junit.framework.Assert;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;

public class RegisterSteps {
	
	WebDriver driver;
	HomePage hp;
	LoginPage lp;
	AccountRegistrationPage regpage;

	
	@Given("the navigates to Register Account page")
	public void the_navigates_to_register_account_page() {
		
		BaseClass.getLogger(LoginSteps.class).info("Navigates to register page");
		hp=new HomePage(BaseClass.getDriver());
		hp.clickMyAccount();
		hp.clickRegister();
	   
	}

	@When("the user enters the details into below fields")
	public void the_user_enters_the_details_into_below_fields(io.cucumber.datatable.DataTable dataTable) {
		
		BaseClass.getLogger(LoginSteps.class).info("user enter tha all the fields in registration page");
	    //datamap in to convert to asMap	
		Map<String, String> dataMap=dataTable.asMap(String.class, String.class);
		
		regpage=new AccountRegistrationPage(BaseClass.getDriver());
		regpage.setFirstName(dataMap.get("firstname"));
		regpage.setLastName(dataMap.get("lastname"));
		regpage.setEmail(BaseClass.randomeNumber()+"@gmail.com");
		regpage.setTelephone(dataMap.get("telephone"));
		regpage.setPasswrod(dataMap.get("password"));
		regpage.setConfirmPassword(dataMap.get("password"));
	}

	@When("the user selects Privacy Policy")
	public void the_user_selects_privacy_policy() {
		BaseClass.getLogger(LoginSteps.class).info("clicks on privacy policy ");
	   regpage.setPrivacyPolicy();
	}

	@When("the user clicks on Continue button")
	public void the_user_clicks_on_continue_button() {
		BaseClass.getLogger(LoginSteps.class).info("clicks on continue button");
	   regpage.clickContinue();
	}

	@Then("the user account should get created successfully")
	public void the_user_account_should_get_created_successfully() {
		BaseClass.getLogger(LoginSteps.class).info("verify success message");
	   
		String confmsg=regpage.getConfirmationMsg();
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
	}


	
	
	

}
