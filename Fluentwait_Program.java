package basics.programs;
import java.time.Duration;
	import java.util.NoSuchElementException;

	import org.openqa.selenium.By;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.FluentWait;

	public class Fluentwait_Program

	{
	        public static void main(String[] args) throws InterruptedException {
	                ChromeDriver        driver=new ChromeDriver();
	                driver.get("https://www.google.com/");
	                driver.manage().window().maximize();
	              FluentWait wait = new FluentWait(driver).withTimeout(Duration.ofSeconds(10)).pollingEvery(Duration.ofMillis(400)).ignoring(NoSuchElementException.class);
	           wait.until(ExpectedConditions.titleIs("Rani"));
	              
	                driver.findElement(By.id("APjFqb")).sendKeys("SRK");
	        

	        }
	}

