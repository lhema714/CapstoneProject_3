package automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import automation.pages.InventoryPage;
import automation.pages.LoginPage;
import java.util.Map;


/**
 * LoginTest extends BaseTest and it has test method login which uses 
 * data provider for reading multiple data from excel
 */
public class LoginTest extends BaseTest {

    /**Method takes multiple data from dataprovider and login to swag labs url
     * @param row
     * @throws InterruptedException
     */
    @Test(dataProvider = "readExcelData", dataProviderClass = automation.utilities.ExcelDataProvider.class)
    public void loginTest(Map<String, String> row) throws InterruptedException {

        String user = row.get("username");
        System.out.println("user"+user);
        String password = row.get("password");
        System.out.println("password"+password);
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);

        Assert.assertTrue(loginPage.getTitle().contains("Swag Labs"), "title is correct");
        loginPage.login(user, password);
        String type = row.get("type");
        System.out.println("type"+type);
        String expectedTitle = row.get("expectedTitle");
        String expectedError = row.get("expectedError");
        //verify positive test data logins successfully
        if ("positive".equalsIgnoreCase(type)) {
            Assert.assertTrue(loginPage.getTitle().contains(expectedTitle), "Post-login title match");
            inventoryPage.logout();
        }
        //verify invalid test data contains error message
        else {
            Assert.assertTrue(loginPage.getErrorMessage().contains(expectedError), "Error message matched");
        }

    }
}
    

