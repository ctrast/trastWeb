package support.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.testng.ITestContext;
import org.testng.annotations.BeforeSuite;

import java.io.IOException;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/java/features", glue = {"stepdefinitions", "hooks"}, plugin = {"json:test-output/cucumber-reports/Cucumber.json", "pretty", "html:target/cucumber-report.html"})
public class TestRunner extends AbstractTestNGCucumberTests {

//    @BeforeSuite
//    void beforetestexecution(@notnull ITestContext arg0) throws IOException {
//        //Files that exist from a previous run exist in the output folder src/test/resources/FailedTests/
//        //to ensure the folder remains the donotdelteme file shall remain in the FailedTests folder
//        removeFailedFiles();
//
//    }
}


