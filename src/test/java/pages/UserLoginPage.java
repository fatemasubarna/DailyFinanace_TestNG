package pages;

import config.Setup;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UserLoginPage extends Setup {
    @FindBy(id="email")
    WebElement txtEmail;

    @FindBy(id="password")
    WebElement txtPassword;

    @FindBy(css = "[type=submit]")
    WebElement btnSubmit;

    // Message locator
    @FindBy(xpath = "//p[normalize-space()='Invalid email or password']")
    public WebElement invalidCredentialMessage;

    public UserLoginPage(WebDriver driver){
        PageFactory.initElements(driver, this);
    }

    public void doUserLogin(String email, String password){
//        txtEmail.click();
//        txtEmail.sendKeys(Keys.chord(Keys.COMMAND, "a"));
//        txtEmail.sendKeys(Keys.BACK_SPACE);
        txtEmail.clear();
        ((JavascriptExecutor) driver).executeScript("arguments[0].dispatchEvent(new Event('input'));", txtEmail);
        txtEmail.sendKeys(email);
        txtPassword.click();
        txtPassword.sendKeys(Keys.chord(Keys.COMMAND, "a"));
        txtPassword.sendKeys(Keys.BACK_SPACE);
        txtPassword.sendKeys(password);

        btnSubmit.click();


    }
}
