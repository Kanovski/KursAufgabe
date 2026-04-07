package POMpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    protected static final String baseUrl = "http://training.skillo-bg.com:4300";

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ================= NAVIGATION =================
    protected String getExpectedUrl(String urlSuffix) {
        return baseUrl + urlSuffix;
    }

    public void navigateTo(String urlSuffix) {
        driver.get(getExpectedUrl(urlSuffix));
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // ================= WAIT HELPERS =================
    protected WebElement waitAndVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitAndClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void click(By locator) {
        waitAndClickable(locator).click();
    }

    protected void waitForUrl(String url) {
        wait.until(ExpectedConditions.urlToBe(url));
    }

    protected void waitForUrlToContain(String part) {
        wait.until(ExpectedConditions.urlContains(part));
    }
}