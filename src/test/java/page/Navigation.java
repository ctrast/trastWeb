package page;

import io.cucumber.core.logging.Logger;
import io.cucumber.core.logging.LoggerFactory;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;
import java.util.function.Supplier;

public class Navigation {

    Logger logger = LoggerFactory.getLogger(Navigation.class);


    private final WebDriver driver;

    public Navigation(WebDriver driver) {
        this.driver = driver;
    }


    public interface Element {
        By SEARCH_EDIT = By.xpath("//*[@name='q']");
        By SEARCH_BTN = By.xpath("(//input[@class=''])[2]");
    }


    public void clickLink(String linkName) {
        List<WebElement> links = driver.findElements(By.tagName("a"));
        try {
            for (WebElement link : links) {
                if (link.getText().equals(linkName)) {
                    link.click();
                    break;
                }
            }
        } catch (Exception e) {
            logger.error(e, () -> "Could not click link: " + linkName);
        }
    }

    public void goTo(String url) {
        driver.get(url);
    }

    public void searchFor(String search_value) {
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.visibilityOfElementLocated(Element.SEARCH_EDIT));
        driver.findElement(Element.SEARCH_EDIT).sendKeys(search_value);
        driver.findElement(Element.SEARCH_EDIT).sendKeys(Keys.ENTER);
    }

    public void getPageTitle(SoftAssert softAssert, String expectedTitle) {
        waitForPageToLoad(driver);
        String currentTitle = driver.getTitle();
        if (currentTitle.equals(expectedTitle)) {
            softAssert.assertTrue(true, "LOOK HERE ################ Title is correct " + currentTitle);
            Supplier<String> message = () -> "Expected Title Matches";
            logger.info(message);
        } else {
            softAssert.assertTrue(false, "LOOK HERE ################ Title is INCORRECT " + currentTitle);
            Supplier<String> message = () -> "Expected Title DOES NOT Match";
            logger.warn(message);
        }

    }

    public void waitForPageToLoad(WebDriver driver) {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));
    }


}
