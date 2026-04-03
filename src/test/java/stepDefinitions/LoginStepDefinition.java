package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.junit.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginStepDefinition {

	WebDriver driver;

	@Given("user is already on Login Page")
	public void user_already_on_login_page() {

		// ✅ No need to set path manually
		WebDriverManager.chromedriver().setup();

		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

	@When("title of login page is Free CRM")
	public void title_of_login_page_is_free_CRM() {

		String title = driver.getTitle();
		System.out.println("Page Title: " + title);

		Assert.assertTrue(title.contains("OrangeHRM"));
	}

//	@Then("user enters {string} and {string}")
//	public void user_enters_username_and_password(String username, String password) {
//
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//
//		driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys(username);
//		driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys(password);
//	}

	@Then("user enters {string} and {string}")
	public void user_enters_username_and_password(String username, String password) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement usernameField = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.name("username"))
		);

		WebElement passwordField = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.name("password"))
		);

		usernameField.sendKeys(username);
		passwordField.sendKeys(password);
	}

	@Then("user clicks on login button")
	public void user_clicks_on_login_button() {

		WebElement loginBtn = driver.findElement(By.xpath("//button[@type=\"submit\"]"));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", loginBtn);
	}

	@Then("user is on home page")
	public void user_is_on_home_page() {

		String title = driver.getTitle();
		System.out.println("Home Page Title: " + title);

		Assert.assertEquals("OrangeHRM", title);
	}

	@Then("user moves to new contact page")
	public void user_moves_to_new_contact_page() {

		driver.switchTo().frame("mainpanel");

		Actions action = new Actions(driver);
		action.moveToElement(
				driver.findElement(By.xpath("//a[contains(text(),'Contacts')]"))
		).perform();

		driver.findElement(By.xpath("//a[contains(text(),'New Contact')]")).click();
	}

	@Then("user enters contact details {string} and {string} and {string}")
	public void user_enters_contacts_details(String firstname, String lastname, String position) {

		driver.findElement(By.id("first_name")).sendKeys(firstname);
		driver.findElement(By.id("surname")).sendKeys(lastname);
		driver.findElement(By.id("company_position")).sendKeys(position);

		driver.findElement(By.xpath("//input[@type='submit' and @value='Save']")).click();
	}

	@Then("Close the browser")
	public void close_the_browser() {
		driver.quit();
	}
}