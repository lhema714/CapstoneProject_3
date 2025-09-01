package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Process_Discovery1_TestNG {
    	// declaring webdriver
    	WebDriver driver;
    	@BeforeClass
    	public void setup() throws InterruptedException{
    		driver = new ChromeDriver();
    		driver.manage().window().maximize();
            // Open Automation Anywhere website
    		driver.get("https://www.automationanywhere.com/");
    		Thread.sleep(3000);
    	}
    	
    	@Test
    	public void testProcessDiscovery() throws InterruptedException {
        WebElement acceptCookies = driver.findElement(By.xpath("//button[@id='onetrust-accept-btn-handler']"));
        if(acceptCookies.isDisplayed()) {
        	acceptCookies.click();
        }
        // Mouse over "Products"
        WebElement productsMenu = driver
                .findElement(By.xpath("//a[normalize-space()='Products' and contains(@href,'/products')]"));
        Actions actions = new Actions(driver);
        actions.moveToElement(productsMenu).perform();
        Thread.sleep(2000); // wait for dropdown

        // Clicking on "Process Discovery"
        WebElement processDiscoveryLink = driver.findElement(By.xpath("//a[normalize-space()='Process Discovery']"));
        processDiscoveryLink.click();
        Thread.sleep(5000); // wait for navigation

        // Verify after clicking on Process Discovery user is navigated to specified url
        String expectedUrl = "https://www.automationanywhere.com/products/process-discovery";
        String actualUrl = driver.getCurrentUrl();

        if (actualUrl.replaceAll("/$", "").equalsIgnoreCase(expectedUrl.replaceAll("/$", ""))) {
            System.out.println("Navigation successful: " + actualUrl);
        } else {
            System.out.println("Navigation failed. Current URL: " + actualUrl);
        }

       
    }
    	@AfterClass
    	public void tearDown() throws InterruptedException{
    		driver.quit();
    		
    	}
}