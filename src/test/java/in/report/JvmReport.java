package in.report;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;


public class JvmReport {
	
	public static void generateJvmReport(String jsonPath) {
		// TODO Auto-generated method stub
		
		File  f = new File(System.getProperty("user.dir")+"\\target\\JvmR");
		
//		 Add details
		
		Configuration  c = new Configuration(f, "Adactin Hotel Application");
		
		c.addClassifications("platform", "window");
		c.addClassifications("sprint", "2 weeks");
		c.addClassifications("Env","QA");
		c.addClassifications("version","JDK 21");
		
		
		List<String> li = new ArrayList<String>();
		
		li.add(jsonPath);
		
		
		ReportBuilder  r = new ReportBuilder(li, c);
		
		r.generateReports();

	}

}
