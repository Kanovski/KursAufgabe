package PageFactoryPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePageFactory {

    protected WebDriver driver;
    protected String baseUrl = "http://training.skillo-bg.com:4300";

    public BasePageFactory(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Navigate to a specific URL
    public void navigateTo(String urlSuffix) {
        driver.get(baseUrl + urlSuffix);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}