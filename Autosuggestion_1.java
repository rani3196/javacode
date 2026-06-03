import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggestion_1 {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");

		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
	WebElement s1 =	driver.findElement(By.xpath("(//input[@name='q'])"));
	s1.sendKeys("books");
	Thread.sleep(2000);
		List <WebElement>  list = (List<WebElement>) driver.findElements(By.xpath("//li[@class='Swx5kP']"));
		list.get(3).click();
	}

}
