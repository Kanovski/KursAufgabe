package PageFactoryTests;

import POMpages.HomePage;
import Utils.TestListener;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

/**
 * Takes about 2  minutes
 * Precondition :non-registered user
 * Test class for Home page using Page Factory.
 * Ensures all five scenarios pass successfully.
 * These tests with failure results are in FailureScreenshots
 */
@Listeners(TestListener.class)
public class HomeTestPageFactory extends BaseTestPageFactory {

    private HomePage homePage;

    @BeforeMethod
    public void setUpHomePage() {

        homePage = new HomePage(driver);
    }

    @Test(priority = 1, description = "Verify Home button is visible")
    public void testHomeButtonVisible() {
        homePage.navigateToHome();
        Assert.assertTrue(homePage.isHomeButtonDisplayed(), "Home button should be visible");
    }

    @Test(priority = 2, description = "Verify navigation to Login page")
    public void verifyLoginButtonNavigation() {
        homePage.navigateToHome();
        Assert.assertTrue(homePage.isLoginButtonDisplayed(), "Login button should be visible");
        homePage.clickLoginButton();
        Assert.assertTrue(driver.getCurrentUrl().contains("login"), "Should navigate to login page");
    }

    @Test(priority = 3, description = "Verify posts are visible on Home page")
    public void verifyPostsPageNavigation() {
        homePage.navigateToHome();
        homePage.clickHome();
        Assert.assertTrue(homePage.arePostsVisible(), "Posts should be visible on Home page");
    }

    @Test(priority = 4, description = "Negative test: Verify Like button is hidden for guests")
    public void testLikeButtonNotPresent() {
        homePage.navigateToHome();
        boolean isPresent = homePage.isLikeButtonPresent();
       //Expected False  not  logged  in
        Assert.assertFalse(isPresent, "Error: Like button found, but it should be hidden for guests!");
        System.out.println("Success: Like button is not found, as expected.");
    }

    @Test(priority = 5, description = "Verify post dates are displayed")
    public void verifyPostDatesDisplayed() {
        homePage.navigateToHome();
        Assert.assertTrue(homePage.arePostDatesValid(), "Post dates should be valid and visible");
    }
    @AfterMethod (alwaysRun = true)
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
