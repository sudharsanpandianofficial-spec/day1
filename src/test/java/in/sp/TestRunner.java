package in.sp;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.SnippetType;
import cucumber.api.junit.Cucumber;
import in.report.JvmReport;





@RunWith(Cucumber.class)
@CucumberOptions(features = "src//test//resources//Feature" ,
glue = "in.step", strict= true ,dryRun = false, monochrome = true,
snippets = SnippetType.CAMELCASE,
//tags = {"@Regression,@Smoke"},
plugin = {"pretty","html:target\\HTMLreport", "json:target\\adactin.json", "rerun:target\\rerunfile.txt"}

		)
public class TestRunner {
	
	@AfterClass
	public static void jvmreportcreation() {
	
		 JvmReport.generateJvmReport("target\\adactin.json");

	}

}
