package POMtests;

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
 * Test class for Home page using Page Object Model.
 * Ensures all five scenarios pass successfully.
 * These tests with failure results are in FailureScreenshots
 */
@Listeners(TestListener.class)
public class HomeTest extends BaseTest {

    private HomePage homePage;

    @BeforeMethod
    public void setUpHomePage() {
        super.setUp(); // open browser and go to base URL
        homePage = new HomePage(driver);
    }

    @Test(priority = 1)
    public void testHomeButtonVisible() {
        Assert.assertTrue(homePage.isHomeButtonDisplayed(), "Home button should be visible");
    }

    @Test(priority = 2)
    public void verifyLoginButtonNavigation() {
        Assert.assertTrue(homePage.isLoginButtonDisplayed(), "Login button should be visible");
        homePage.clickLoginButton();
        // Wait for login page to load
        Assert.assertTrue(driver.getCurrentUrl().contains("login"), "Should navigate to login page");
    }
//
    @Test(priority = 3, description = "Verify posts are visible on Home page")
    public void verifyPostsPageNavigation() {
        // Navigate to Home page freshly
        homePage.navigateToHome();
        homePage.clickHome(); // ensure the Home button click refreshes posts
        Assert.assertTrue(homePage.arePostsVisible(), "Posts should be visible on Home page");
    }

    @Test(priority = 4)// the  LIKE BUTTON IS MISSING negative  test
    public void testLikeButtonNotPresent() {

        boolean isPresent = homePage.isLikeButtonPresent();

        //  must  not  exist (expected: false)
        Assert.assertFalse(isPresent, "Error.the  Button is  possible  to be located");

        // 3.test passed (the button is  missing)
        System.out.println("Success. The button is not Found,as it  was expected");
    }

    @Test(priority = 5)
    public void verifyPostDatesDisplayed() {
        homePage.navigateToHome();
        Assert.assertTrue(homePage.arePostDatesValid(), "Post dates should be valid and visible");
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}