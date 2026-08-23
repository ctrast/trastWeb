package stepdefinitions;

import drivers.WebDriverFactory;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;

import org.testng.asserts.SoftAssert;
import page.Navigation;

public class CommonSteps {

    SoftAssert softAssert = new SoftAssert();

    WebDriver driver = WebDriverFactory.getDriver();
    Navigation navigation = new Navigation(driver);




    @And("the page title should be {string}")
    public void pageTitleShouldBe(String expectedTitle) {
        navigation.getPageTitle(softAssert, expectedTitle);
    }

    @Given("I navigate to {string}")
    public void INavigateTo(String url) {
        navigation.goTo(url);
    }

    @And("I search for the value {string}")
    public void iSearchForTheValue(String search_value) {
        navigation.searchFor(search_value);
    }

    @Then("the results are asserted")
    public void theResultsAreAsserted() {
        // Write code here that turns the phrase above into concrete actions
        this.softAssert.assertAll();
    }

    @And("I select the link name {string}")
    public void iSelectTheLinkName(String link_name) {
     navigation.clickLink(link_name);
    }
}
