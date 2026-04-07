package POMpages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
//Precondition not registered user
public class HomePageFactory extends BasePage {

    // Locators  Page Factory ---
    @FindBy(id = "nav-link-login")
    private WebElement loginButton;

    @FindBy(id = "nav-link-home")
    private WebElement homeButton;

    @FindBy(css = ".post-card")
    private List<WebElement> posts;

    @FindBy(css = ".post-date")
    private List<WebElement> postDates;


    @FindBy(id = "like-button-id")
    private List<WebElement> likeButtons;

    public HomePageFactory(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // --- Navigation ---
    public void navigateToHome() {
        navigateTo("/posts/all");
        waitUntilHomeButtonVisible();
    }


    public boolean isHomeButtonDisplayed() {
        try {
            return homeButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLoginButtonDisplayed() {
        try {
            return loginButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickLoginButton() {
        loginButton.click();
    }

    public void clickHome() {
        homeButton.click();
    }

    public boolean isLikeButtonPresent() {

        return !likeButtons.isEmpty();
    }

    public boolean arePostsVisible() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.visibilityOfAllElements(posts));
            return !posts.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean arePostDatesValid() {
        return !postDates.isEmpty();
    }

    // --- Изчаквания ---
    public void waitUntilHomeButtonVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(homeButton));
    }
}
