package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By loginButton   = By.cssSelector("button[type='submit']");
    private final By flashMessage  = By.id("flash");
    private final By logoutButton  = By.cssSelector("a.button.secondary");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public LoginPage enterUsername(String username) {
        WebElement f = wait.until(
                ExpectedConditions.visibilityOfElementLocated(usernameField));
        f.clear();
        f.sendKeys(username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        WebElement f = wait.until(
                ExpectedConditions.visibilityOfElementLocated(passwordField));
        f.clear();
        f.sendKeys(password);
        return this;
    }

    public LoginPage clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        return this;
    }

    public LoginPage login(String username, String password) {
        return enterUsername(username).enterPassword(password).clickLoginButton();
    }

    public String getFlashMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(flashMessage)).getText();
    }

    public boolean isLogoutButtonPresent() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton));
            return true;
        } catch (Exception e) { return false; }
    }

    public String getCurrentUrl() { return driver.getCurrentUrl(); }
}