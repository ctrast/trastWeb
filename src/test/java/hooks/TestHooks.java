package hooks;

import drivers.WebDriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class TestHooks {

    @Before
    public void setUp() {
        WebDriverFactory.getDriver();
    }

    @After
    public void tearDown() {
        WebDriverFactory.quitDriver();
    }
}
