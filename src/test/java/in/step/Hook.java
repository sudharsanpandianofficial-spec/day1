package in.step;



import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import cucumber.api.Scenario;
import cucumber.api.java.After;
import cucumber.api.java.Before;
import in.base.BaseClass;

public class Hook extends BaseClass {
	
	
	@Before
	public void launch() {

		launchChrome();
		driver.get("https://adactinhotelapp.com/");

	}
	
	@After
	public void failedTc(Scenario s) {
	
		if(s.isFailed()) {
			TakesScreenshot ts = (TakesScreenshot) driver;
			byte[] screenshotAs = ts.getScreenshotAs(OutputType.BYTES);
			
			s.embed(screenshotAs, "image/png");
		}
	}

}
