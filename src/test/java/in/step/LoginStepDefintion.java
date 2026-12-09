package in.step;

import java.util.List;
import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import in.base.BaseClass;
import in.pojo.LoginPojo;
import io.cucumber.datatable.DataTable;




public class LoginStepDefintion extends BaseClass {
	




@When("User enters invalid username and password")
public void userEntersInvalidUsernameAndPassword() {

	LoginPojo l = new LoginPojo();
	
	WebElement username = l.getUsername();
	username.sendKeys("Lenin");
	
//	4 invalid user and password
	
	
	l.getPassword().sendKeys("123232");
	
	System.out.println(System.getProperty("user.dir"));


}


//@When("User enters invalid username and invalid password")
//public void user_enters_invalid_username_and_invalid_password() {
//	
//	
//	
////	driver.findElement(By.id("username")).sendKeys("Lenin");
////	driver.findElement(By.id("password")).sendKeys("23242");
//	
//  
//}

@When("User clicks on login button")
public void user_clicks_on_login_button() {
	
	
	LoginPojo l = new LoginPojo();
	
	l.getLogin().click();
	
   
}

@Then("Users should see the error message")
public void users_should_see_the_error_message() {
	LoginPojo l = new LoginPojo();
	
	WebElement errorMsg = l.getErrorMsg();
	

	System.out.println(errorMsg.getText());
	
//	Invalid Login details or Your Password might have expired. Click here to reset your password
	
	String text = errorMsg.getText();
	
	String actual = text.substring(text.indexOf('I'), text.indexOf('d')+1);
	
	String expected = "Invalid";
	
//	Assert.assertEquals("Mis matching", expected, actual);
//	System.out.println("Success");

	
  
}



// Scenerio 2



@When("User enters  valid username and password")
public void userEntersValidUsernameAndPassword(DataTable d) {
   
	LoginPojo l = new LoginPojo();
	
//	
////	 one dimesional data 
//	List<String> alldatas = d.asList();
////	["kumar","jamal","LeninSudharsan","June@123"23432|243|]
//	
//	

//	Two Dimensional Data
	
//	List<List<String>> asLists = d.q();
//	
//	String user = asLists.get(0).get(1);
	
	
	
//	one Dimensional map
	
//	Map<String, String> m = d.asMap(String.class, String.class);
//	String user = m.get("username");
//	String pass = m.get("password");
	

	
	List<Map<String, String>> m = d.asMaps();
	
	String user = m.get(2).get("username");
	
	
	WebElement username = l.getUsername();
	username.sendKeys(user);
	
    String pass = m.get(2).get("password");
	
	l.getPassword().sendKeys(pass);
}

@Then("Users should redirect to the page")
public void usersShouldRedirectToThePage() {
 
	String expectedURL = "https://adactinhotelapp.com/SearchHotel.php";
	
	String actual = driver.getCurrentUrl();
	
//	Assert.assertEquals("check the url", expectedURL, actual);
	
	
}



// Scenerio 3

@When("User enters invalid {string} and {string}")
public void userEntersInvalidAnd(String user, String pass) {
LoginPojo l = new LoginPojo();
	
	WebElement username = l.getUsername();
	username.sendKeys(user);
	
//	4 invalid user and password
	
	
	l.getPassword().sendKeys(pass);


	

}




	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	
// public	WebDriver driver ;
//	
//@Given("User is on the login page")
//public void user_is_on_the_login_page() {
//
//	
//	driver = new ChromeDriver();
//	
//	driver.get("https://adactinhotelapp.com/");
//}
//
//
//
//@When("User enters invalid username and invalid password")
//public void user_enters_invalid_username_and_invalid_password() {
//	
//	driver.findElement(By.id("username")).sendKeys("Lenin");
//	driver.findElement(By.id("password")).sendKeys("23242");
//}
//
//
//
//@When("User clicks on login button")
//public void user_clicks_on_login_button() {
//	
//	
//   driver.findElement(By.id("login")).click();
//}
//
//@Then("Users should be redirected to home page")
//public void users_should_be_redirected_to_home_page() {
//	
//	WebElement element = driver.findElement(By.xpath("//b[text()='Invalid Login details or Your Password might have expired. ']"));
//	
//	
//	String expected = "Invalid Login details or Your Password might have expired. ";
//	
//  String  actual = element.getText();
//  
//  Assert.assertEquals("Check the error", "Invalid", "Invalid");
//
//}
//


}
