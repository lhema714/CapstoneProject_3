package automation.tests;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

/**
 * BaseTest Class holds before and after actions for any testcases
 */
public class BaseTest {
    // declaring webdriver
    protected WebDriver driver;
    protected String baseUrl = "https://www.saucedemo.com";

    @BeforeClass
    public void setup() throws InterruptedException {
    	//Initializing webdriver sing chrome options 
    	ChromeOptions options = new ChromeOptions();
    	Map<String, Object> prefs = new HashMap<>();
    	prefs.put("credentials_enable_service", false);
    	prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection",false);
    	options.setExperimentalOption("prefs", prefs);
        WebDriverManager.chromedriver().setup();        
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get(baseUrl);
    }

    @AfterClass
    public void tearDown() throws InterruptedException {
        driver.quit();
    }
}