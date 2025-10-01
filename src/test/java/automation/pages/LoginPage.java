package automation.pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;


/**Login page is object representation of Login UI page
 * It has ui fields mapped as properties 
 * and actions mapped as methods 
 * 
 */
public class LoginPage {
    //Page UI fileds mapped as properties 
    private WebDriver driver;
    private By usernameInput = By.id("user-name");
    private By passwordInput = By.id("password");
    private By loginButton = By.id("login-button");
    private By sideMenu = By.id("react-burger-menu-btn");
    private By logoutLink = By.id("logout_sidebar_link");

    private By errorMessage = By.cssSelector("h3[data-test='error']");
    
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    //Actions on Login page
    private void enterUsername(String username) {
        driver.findElement(usernameInput).clear();
        driver.findElement(usernameInput).sendKeys(username);
    }

    private void enterPassword(String password) {
        driver.findElement(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(password);
    }
    private void clickLogin() {
        driver.findElement(loginButton).click();
    }
    public String getErrorMessage() {
        try {
            return driver.findElement(errorMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public void login(String user, String password) throws InterruptedException {

        enterUsername(user);
        enterPassword(password);
        clickLogin();

    }

	public void logout() {
		driver.findElement(sideMenu).click();
		driver.findElement(logoutLink).click();
	}

}