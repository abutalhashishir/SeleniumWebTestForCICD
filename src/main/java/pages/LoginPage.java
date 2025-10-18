package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    @FindBy(xpath = "//input[@id='email']")
    private WebElement emailField;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginBtn;

    @FindBy(xpath = "//*[@id='success-msg']/div[1]/div/span[1]")
    private WebElement successMessage;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void loginPageFill(String emailText, String passwordText) throws InterruptedException {
        emailField.sendKeys(emailText);
        Thread.sleep(1000);
        passwordField.sendKeys(passwordText);
        Thread.sleep(1000);
        loginBtn.click();
        Thread.sleep(5000);
    }

    public String getSuccessMessage() {
        return successMessage.getText();
    }
}
