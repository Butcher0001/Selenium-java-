package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    WebDriver driver;

    // Locators
    By emailField = By.id("formEmail");
    By passwordField = By.id("formPassword"); 

    By loginButton = By.xpath("//button[@class='login-button']");

    By eyeIcon = (By.cssSelector("img.password-visible"));

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String formEmail) {
        driver.findElement(emailField).sendKeys(formEmail);
    }

    public void enterPassword(String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement passwordInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("formPassword")));
        passwordInput.sendKeys(password);
    }


    public void clickLogin() {
    	By loginButton = By.xpath("//button[contains(@class, 'login-button')]");

        driver.findElement(loginButton).click();
    }

    public boolean isLoginButtonEnabled() {
        return driver.findElement(loginButton).isEnabled();
    }

    public boolean isPasswordMasked() {
    	return driver.findElement(passwordField).getAttribute("type").equals("password");

    }

    public boolean isEyeIconVisible() {
        return driver.findElement(eyeIcon).isDisplayed();
    }
    
}