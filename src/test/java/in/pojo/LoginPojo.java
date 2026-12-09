package in.pojo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import in.base.BaseClass;

public class LoginPojo  extends BaseClass {
	

	
	public LoginPojo() {
		
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(id = "username")
	private WebElement username;
	
	
	@FindBy(id="password")
	private WebElement password;
	
	
	@FindBy(id="login")
	private WebElement login;
	
	
	@FindBy(xpath = "//b[contains(text(),'Invalid Login details')]")
	private WebElement errorMsg;
	
	

	
	public WebElement getErrorMsg() {
		return errorMsg;
	}




	public WebElement getLogin() {
		return login;
	}




	public WebElement getUsername() {
		return username;
	}





	public WebElement getPassword() {
		return password;
	}



	
	
	


}
