package in.sp;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.SnippetType;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features = "@target\\rerunfile.txt" ,
glue = "in.step", strict= true ,dryRun = false, monochrome = true)
public class TestRerunner {

}
