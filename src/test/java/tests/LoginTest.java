package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.BaseTest;

public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "TC01 - Valid Login")
    public void testValidLogin() {
        LoginPage page = new LoginPage(getDriver());
        page.login("tomsmith", "SuperSecretPassword!");

        Assert.assertTrue(
                page.getFlashMessage().contains("You logged into a secure area!"),
                "Success message not found!");
        Assert.assertTrue(
                page.getCurrentUrl().contains("secure"),
                "URL should contain 'secure'");
        Assert.assertTrue(
                page.isLogoutButtonPresent(),
                "Logout button should be visible");
    }

    @Test(priority = 2, description = "TC02 - Invalid Login")
    public void testInvalidLogin() {
        LoginPage page = new LoginPage(getDriver());
        page.login("wrongusername", "wrongpassword");

        Assert.assertTrue(
                page.getFlashMessage().contains("Your username is invalid!"),
                "Error message not found!");
        Assert.assertFalse(
                page.getCurrentUrl().contains("secure"),
                "Should not redirect to secure area");
    }

    @Test(priority = 3, description = "TC03 - Empty Fields")
    public void testEmptyFieldsLogin() {
        LoginPage page = new LoginPage(getDriver());
        page.clickLoginButton();

        String msg = page.getFlashMessage();
        Assert.assertNotNull(msg, "Flash message should not be null");
        Assert.assertFalse(msg.trim().isEmpty(),
                "Flash message should not be empty");
        Assert.assertFalse(
                page.getCurrentUrl().contains("secure"),
                "Should not redirect to secure area");
    }
}