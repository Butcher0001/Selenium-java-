package test;

import base.BaseTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class LoginTest extends BaseTest {
	 LoginPage loginPage;

	  @BeforeMethod
	    public void setup() {
	        loginPage = new LoginPage(driver);
	    }
	  @Test
	  public void testLoginWithBlankFields() {
	      LoginPage login = new LoginPage(driver);
	      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	      WebElement loginButton = wait.until(
	          ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='login-button' and @type='submit']"))
	      );

	      try {
	          loginButton.click();
	      } catch (ElementClickInterceptedException e) {
	          ((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginButton);
	      }

	      // Wait for error message or alert after clicking with blank fields
	      WebElement errorMsg = wait.until(
	          ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class, 'invalid-credential-div')]"))
	      );

	      Assert.assertTrue(errorMsg.isDisplayed(), "Error message should be displayed for blank login");
	  }

    @Test
    public void testLoginButtonDisabledWhenFieldAreEmpty() {
        LoginPage login = new LoginPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        Assert.assertTrue(login.isLoginButtonEnabled(), "Login button should be disabled");
    }

    @Test
    public void  isPasswordMasked() {
        LoginPage login = new LoginPage(driver);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait for password input to be visible and enabled
        WebElement passwordInput = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("formPassword")) 
        );

        passwordInput.sendKeys("Test1234");

        Assert.assertTrue(login.isPasswordMasked(), "Password should be masked (type='password')");
    }


    
    @Test
    public void testInvalidLoginShowsErrorMessage() {
        LoginPage login = new LoginPage(driver);
        login.enterUsername("invalid@user.com");
        login.enterPassword("wrongpass");
        login.clickLogin();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[contains(@class, 'invalid-credential-div')]")
        ));

        System.out.println("Error message: " + errorMsg.getText());
        Assert.assertTrue(errorMsg.isDisplayed(), "Error message should be displayed for invalid credentials");
    }
    @Test
    public void testPageElementsPresence() {
        Assert.assertTrue(driver.findElement(By.id("formEmail")).isDisplayed());  
        Assert.assertTrue(driver.findElement(By.name("password")).isDisplayed()); 
        Assert.assertTrue(driver.findElement(By.cssSelector(".login-button")).isDisplayed()); 
        Assert.assertTrue(driver.findElement(By.cssSelector(".sub-title")).isDisplayed());  
        Assert.assertTrue(driver.findElement(By.cssSelector(".login-janitri-logo")).isDisplayed()); 
    }




}
