package selenium.programs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import testngprograms.ListnersLogic;
@Listeners(ListnersLogic.class)
public class LogintoAmamzon_Assertion1  extends ListnersLogic


{
	
	@Test
	public void Login() throws InterruptedException {
		 driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement e1 = wait
				.until(ExpectedConditions.visibilityOfElementLocated((By.id("nav-link-accountList-nav-line-1"))));
		Actions a1 = new Actions(driver);
		a1.moveToElement(e1).perform();

		driver.findElement(By.xpath("//span[text()='Sign in']")).click();

		WebElement username = driver.findElement(By.id("ap_email_login"));
		username.sendKeys("7875728882");
		driver.findElement(By.className("a-button-input")).click();

		WebElement Password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ap_password")));
		Password.sendKeys("kakade1996");

		driver.findElement(By.id("signInSubmit")).click();
		// Assert.assertEquals(driver.getTitle(), "Online Shopping site in India: Shop
		// Online for Mobiles, Books, Watches, Shoes and More - Amazon.in");
		Thread.sleep(5000);

		WebElement e0 = wait.until(ExpectedConditions.visibilityOfElementLocated((By.xpath("//span[@class='nav-line-2 ']"))));
		if (e0.isDisplayed() && e0.isEnabled()) {
			Actions a2 = new Actions(driver);
			a2.moveToElement(e0).perform();
		}
		WebElement logout = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Sign Out']")));
		logout.click();
		
		WebElement e3 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='claim-collection-container']/h1")));
		e3.click();
		Thread.sleep(5000);
		Assert.assertEquals(e3.getText(), "AutoSign in or create account");
		
				

	}
}
