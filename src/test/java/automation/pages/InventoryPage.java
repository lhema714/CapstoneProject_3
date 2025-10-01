package automation.pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

/**
 * Inventory page is object representation of Inventory UI page It has ui fields
 * mapped as properties and actions mapped as methods
 * 
 */
public class InventoryPage {
	// Page UI fileds mapped as properties
	private WebDriver driver;
	private By sideMenu = By.id("react-burger-menu-btn");
	private By logoutLink = By.id("logout_sidebar_link");

	public InventoryPage(WebDriver driver) {
		this.driver = driver;
	}
	// Actions on Invenntory page

	public String getTitle() {
		return driver.getTitle();
	}

	public void logout() {
		driver.findElement(sideMenu).click();
		driver.findElement(logoutLink).click();
	}

}