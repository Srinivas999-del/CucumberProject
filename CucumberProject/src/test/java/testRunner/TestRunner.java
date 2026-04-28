package testRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		
		//features= {".//Features"},  //execute all feature files of all step definitions
		//features= {".//Features/login.feature"},  //execute only particular feature file
		//features= {".//Features/Register.feature"},  //execute only register feature file
		//features= {".//Features/LoginDDTExcel.feature"}, //execute only Login DDTExcel feature file
		features= {".//Features/login.feature", ".//Features/Register.feature"},  //execute multiple feature files of step definitions
		//features= {"@target/rerun.txt"},  //execute only failed test cases--
		glue={"stepsDefinitions", "hooks"},	
		
		plugin= {"pretty", 
				          // "com.avenstack.extentreports.cucumber.adapter.ExtentCucumberAdapter",
				           "html:reports/myreport.html",  //html report
				           // "json:target/cucumber.json", //json report
		                    "rerun:target/rerun.txt" //this line works for suppose any test case failed, that case will display in rerun folder under target folder
		          },
			
		
		dryRun=false,  //"true"-checks mapping between steps and step definition methods all are developed or not
		monochrome=true,  //to avoid junk characters in output
		publish=true  //to publish report in cucumber server(in console section one link is generated for cucumber report link)
		
		//tags="@sanity", // this will execute scenarios tagged with @sanity
		//tags="regression" // this will execute scenarios tagged with @regression
		//tags="@sanity and @regression" // scenarios tagged with both @sanity and @regression
		//tags="@sanity and not @regression" // scenario tagged with @sanity but not tagged with @regression
		//tags="@sanity or @regression" // scenarios tagged with either @sanity or @regression	
	)	

public class TestRunner {
	
	

}
