package testcase;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.Base;
import pages.LoginPage;

public class LoginTest extends Base {

    LoginPage loginPage;

    @BeforeMethod
    public void setup() {
        driver = initializeBrowserAndOpenApplicationURL(prop.getProperty("browserName"));
        loginPage = new LoginPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    @Test(priority = 1)
    public void loginValidUser() throws InterruptedException {
        loginPage.loginPageFill(dataProp.getProperty("Email"), dataProp.getProperty("Password"));
        assertEquals(loginPage.getSuccessMessage(), dataProp.getProperty("SuccessMessage"), 
                     "Success message does not match!");
    }

    @Test(priority = 2)
    public void loginValidUserFailTest() throws InterruptedException {
        loginPage.loginPageFill(dataProp.getProperty("Email"), dataProp.getProperty("Password"));
        assertEquals(loginPage.getSuccessMessage(), dataProp.getProperty("SuccessMessage2"), 
                     "Success message does not match!");
    }
}
