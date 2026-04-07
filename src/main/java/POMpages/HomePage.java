package POMpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
//Precondition not registered user
public class HomePage extends BasePage {
//very  good informed  -searching with id not recommendable -to use xpath or css,
// intelij recommended this way with id
    // --- Locators ---
    private By loginButton = By.id("nav-link-login");
    private By homeButton = By.id("nav-link-home");
    private By posts = By.cssSelector(".post-card");
    private By postDates = By.cssSelector(".post-date");
    private By likeButton = By.id("like-button-id");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // ================= NAVIGATION =================
    public void navigateToHome() {
        navigateTo("/posts/all");
        waitUntilHomeButtonVisible();
    }

    // ================= BUTTONS =================
    public boolean isHomeButtonDisplayed() {
        navigateToHome();
        return waitAndVisible(homeButton).isDisplayed();
    }

    public boolean isLoginButtonDisplayed() {
        navigateToHome();
        return waitAndVisible(loginButton).isDisplayed();
    }

    public void clickHome() {
        navigateToHome();
        click(homeButton);
        waitUntilHomeButtonVisible();
    }

    public void clickLoginButton() {
        navigateToHome();
        click(loginButton);
        waitForUrlToContain("login");
    }

    public boolean isLikeButtonPresent() {
        List<WebElement> elements = driver.findElements(likeButton);
        return !elements.isEmpty();
    }

    public boolean arePostsVisible() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            //Attention separately checked  in another project -passed.
            return wait.until(ExpectedConditions.visibilityOfElementLocated(posts)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean arePostDatesValid() {
        try {

            return !driver.findElements(postDates).isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    // ================= CUSTOM WAITS =================
    public void waitUntilHomeButtonVisible() {
        waitAndVisible(homeButton);
    }

    private List<WebElement> waitAndVisibleAll(By locator) {
        waitAndVisible(locator);
        return driver.findElements(locator);
    }
}

