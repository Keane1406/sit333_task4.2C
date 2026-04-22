package sit707_week4;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;

import static org.junit.Assert.*;

public class BunningsLoginTest {

		WebDriver driver;
		WebDriverWait wait;
		
		// Helper Methods
		private WebElement getEmailField() {
			return wait.until(ExpectedConditions.presenceOfElementLocated(By.id("username")));
		}
		
		private WebElement getPasswordField() {
		    return wait.until(ExpectedConditions.presenceOfElementLocated(By.id("password")));
		}

		private WebElement getLoginButton() {
		    return wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("button[type='submit']")));
		}

		private void forceClick(WebElement element) {
		    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		}
		
		@Before
		public void setUp() {
			WebDriverManager.chromedriver()
				.clearDriverCache()	
				.setup();
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			wait = new WebDriverWait(driver, 10);
			driver.get("https://www.bunnings.com.au/login");
		}
		
//		@Test
//		public void testEmptylogin() {
//			// Click login without entering anything
//			WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
//			loginButton.click();
//			
//			// Check we are still on the login page (failed login)
//			String currentUrl = driver.getCurrentUrl();
//			assertTrue(currentUrl.contains("login"));
//		}
		
		@Test
		public void testEmptylogin() {

		    // Wait for button to exist (not clickable)
		    WebElement loginButton = wait.until(
		            ExpectedConditions.presenceOfElementLocated(By.cssSelector("button[type='submit']"))
		    );

		    // Force click using JavaScript
		    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginButton);

		    // Check we are still on login page
		    String currentUrl = driver.getCurrentUrl();
		    assertTrue(currentUrl.contains("login"));
		}
		
		@Test
		public void testEmptyEmailAndEmptyPassword() {
			WebElement loginButton = getLoginButton();
			forceClick(loginButton);
			String currentUrl = driver.getCurrentUrl();
			assertTrue(currentUrl.contains("login"));
		}
		
		@Test
		public void testInvalidEmailAndEmptyPassword() {
			WebElement emailField = getEmailField();
			emailField.clear();
			emailField.sendKeys("abc");
			WebElement loginButton = getLoginButton();
			forceClick(loginButton);
			String currentUrl = driver.getCurrentUrl();
			assertTrue(currentUrl.contains("login"));
		}
		
		@Test
		public void testEmptyEmailAndInvalidPassword() {
			WebElement passwordField = getPasswordField();
			passwordField.clear();
			passwordField.sendKeys("wrongpassword");
			WebElement loginButton = getLoginButton();
			forceClick(loginButton);
			String currentUrl = driver.getCurrentUrl();
			assertTrue(currentUrl.contains("login"));
		}
		
		@Test
		public void testFakeEmailAndFakePassword() {
			WebElement emailField = getEmailField();
			emailField.clear();
			emailField.sendKeys("klafourcade@daekin.edu.au");
			WebElement passwordField = getPasswordField();
			passwordField.clear();
			passwordField.sendKeys("password");
			WebElement loginButton = getLoginButton();
			forceClick(loginButton);
			String currentUrl = driver.getCurrentUrl();
			assertTrue(currentUrl.contains("login"));
		}
		
		@After
		public void tearDown() {
			if (driver != null) {
				driver.quit();
			}
		}
		
}
